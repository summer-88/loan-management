package com.lipalater.loan.app.organisation.executor;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.RandomUtil;
import com.lipalater.loan.domain.common.cache.CacheUser;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.organisation.enums.OTPBusinessType;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.model.UserRole;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.domain.organisation.repository.UserRoleRepository;
import com.lipalater.loan.domain.shared.IdToModelHandler;
import com.lipalater.loan.domain.util.RedisCacheUtil;
import com.lipalater.loan.dto.organization.user.UserChangePasswordCmd;
import com.lipalater.loan.dto.organization.user.UserCheckOTPCmd;
import com.lipalater.loan.dto.organization.user.UserSaveCmd;
import com.lipalater.loan.dto.organization.user.UserSendOTPCmd;
import com.lipalater.loan.infrastructure.organisation.mapper.UserMapper;
import java.util.Arrays;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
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
  private final RedisCacheUtil redisCacheUtil;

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
    cacheUser.evictCacheByEmail(user.getEmail());
    return userRepository.save(user);
  }

  public String sendEmailOTP(UserSendOTPCmd userOTPCmd) {
    User user = userRepository.findByEmail(userOTPCmd.getEmail())
        .orElseThrow(() -> new BizException("User does not exist"));
    redisCacheUtil.del(OTPBusinessType.FORGET_PASSWORD + ":" + user.getEmail());
    String otpCode = RandomUtil.randomNumbers(6);
    redisCacheUtil.set(OTPBusinessType.FORGET_PASSWORD + ":" + user.getEmail(), otpCode, 300l);
    return otpCode;
  }

  public void checkEmailOTP(UserCheckOTPCmd userCheckOTPCmd) {
    String otpCode = redisCacheUtil.get(
        OTPBusinessType.FORGET_PASSWORD + ":" + userCheckOTPCmd.getEmail());
    Assert.isTrue(CharSequenceUtil.isNotBlank(otpCode), "OTP is expired");
    Assert.isTrue(otpCode.equals(userCheckOTPCmd.getOtp()), "OTP is incorrect");
  }

  public User changePassword(UserChangePasswordCmd userChangePasswordCmd) {
    Assert.isTrue(userChangePasswordCmd.getPassword()
            .equals(userChangePasswordCmd.getConfirmPassword()),
        "Two password are inconsistent");
    User user = userRepository.findByEmail(userChangePasswordCmd.getEmail())
        .orElseThrow(() -> new BizException("User does not exist"));
    cacheUser.evictCacheByEmail(userChangePasswordCmd.getEmail());
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    user.setPassword(encoder.encode(userChangePasswordCmd.getPassword()));
    return userRepository.save(user);
  }
}
