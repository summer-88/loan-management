package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.domain.common.cache.CacheUser;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.model.UserRole;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.domain.organisation.repository.UserRoleRepository;
import com.lipalater.loan.domain.shared.IdToModelHandler;
import com.lipalater.loan.dto.organization.user.UserSaveCmd;
import com.lipalater.loan.infrastracture.organisation.mapper.UserMapper;
import java.util.Arrays;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@RequiredArgsConstructor
@Component
public class UserSaveCmdExe {

  private final UserRepository userRepository;
  private final UserRoleRepository userRoleRepository;
  private final UserMapper userMapper;
  private final CacheUser cacheUser;

  @Transactional(rollbackFor = Exception.class)
  public User execute(UserSaveCmd userSaveCmd) {
    Assert.isTrue(!userSaveCmd.getUserName().equals("admin"),
        "you can not add or edit user named admin");

    User userByName = userRepository.findByUserName(userSaveCmd.getUserName()).orElse(null);
    User userByEmail = userRepository.findByEmail(userSaveCmd.getEmail()).orElse(null);

    if (userSaveCmd.getId() == null) {
      Assert.isTrue(userByName == null, "User name already exists");
      Assert.isTrue(userByEmail == null, "User email already exists");
    } else {
      User exist = userRepository.find(userSaveCmd.getId())
          .orElseThrow(() -> new NotFoundException("id not found"));
      Assert.isTrue(userByName == null || userByName.getId().equals(exist.getId()),
          "User name already exists");
      Assert.isTrue(userByEmail == null || userByEmail.getId().equals(exist.getId()),
          "User email already exists");
    }

    User user = userRepository.save(userMapper.cmdToDomain(userSaveCmd));

    userRoleRepository.deleteByUserId(user.getId());

    userRoleRepository.saveRoles(Arrays.asList(userSaveCmd.getRoleIds().split(","))
        .stream().map(
            r -> UserRole.builder().user(IdToModelHandler.handle(User.class, user.getId()))
                .role(IdToModelHandler.handle(
                    Role.class, Long.parseLong(r))).build()).toList());

    cacheUser.evictCacheByEmail(user.getEmail());

    return user;
  }

  public User resetExecute(Long id, String newPassword) {
    User user = userRepository.find(id).orElseThrow(() -> new BizException("User does not exist"));
    user.setPassword(newPassword);
    return userRepository.save(user);
  }
}
