package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.UpdateUserCommand;
import com.lipalater.loan.app.organisation.cache.CacheUser;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.model.UserRole;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.domain.organisation.repository.UserRoleRepository;
import com.lipalater.loan.domain.shared.IdToModelHandler;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.user.PutUserRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.UserMapper;
import java.util.Arrays;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.USER, action = ActionName.UPDATE)
public class UpdateUserCommandHandler implements
    CommandSourceHandler<UpdateUserCommand, Result> {

  private final UserRepository userRepository;

  private final UserMapper userMapper;

  private final UserRoleRepository userRoleRepository;

  private final CacheUser cacheUser;

  @Override
  @Transactional(rollbackFor = Exception.class)
  public SingleResponse<Result> processCommand(UpdateUserCommand command) {
    PutUserRequest putUserRequest = command.getPutUserRequest();
    Assert.isTrue(!putUserRequest.getUserName().equals("admin"),
        "you can not add or edit user named admin");

    User userByName = userRepository.findByUserName(putUserRequest.getUserName()).orElse(null);
    User userByEmail = userRepository.findByEmail(putUserRequest.getEmail()).orElse(null);

    User exist = userRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.USER, command.getId()));
    Assert.isTrue(userByName == null || userByName.getId().equals(exist.getId()),
        "User name already exists");
    Assert.isTrue(userByEmail == null || userByEmail.getId().equals(exist.getId()),
        "User email already exists");

    User domain = userMapper.putRequestToDomain(putUserRequest);
    domain.setId(command.getId());
    User user = userRepository.save(domain);

    userRoleRepository.deleteByUserId(user.getId());

    userRoleRepository.saveRoles(Arrays.stream(putUserRequest.getRoleIds().split(",")).map(
        r -> {
          UserRole userRole = new UserRole();
          userRole.setUser(user);
          userRole.setRole(IdToModelHandler.handle(Role.class, Long.parseLong(r)));
          return userRole;
        }).toList());

    cacheUser.evictCacheByEmail(user.getEmail());

    return SingleResponse.of(
        Result.builder().resourceId(domain.getId()).build());
  }
}
