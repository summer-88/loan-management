package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.CreateUserCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.model.UserRole;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.domain.organisation.repository.UserRoleRepository;
import com.lipalater.loan.domain.shared.IdToModelHandler;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.user.PostUserRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.UserMapper;
import java.util.Arrays;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.USER, action = ActionName.CREATE)
public class CreateUserCommandHandler implements
    CommandSourceHandler<CreateUserCommand, Result> {

  private final UserRepository userRepository;

  private final UserMapper userMapper;

  private final UserRoleRepository userRoleRepository;

  @Override
  @Transactional(rollbackFor = Exception.class)
  public SingleResponse<Result> processCommand(CreateUserCommand command) {
    PostUserRequest postUserRequest = command.getPostUserRequest();
    Assert.isTrue(!postUserRequest.getUserName().equals("admin"),
        "you can not add or edit user named admin");

    User userByName = userRepository.findByUserName(postUserRequest.getUserName()).orElse(null);
    User userByEmail = userRepository.findByEmail(postUserRequest.getEmail()).orElse(null);

    Assert.isTrue(userByName == null, "User name already exists");
    Assert.isTrue(userByEmail == null, "User email already exists");

    User user = userRepository.save(userMapper.postRequestToDomain(postUserRequest));

    userRoleRepository.saveRoles(Arrays.stream(postUserRequest.getRoleIds().split(",")).map(
        r -> {
          UserRole userRole = new UserRole();
          userRole.setUser(user);
          userRole.setRole(IdToModelHandler.handle(Role.class, Long.parseLong(r)));
          return userRole;
        }).toList());

    return SingleResponse.of(Result.builder().resourceId(
            user.getId())
        .build());
  }
}
