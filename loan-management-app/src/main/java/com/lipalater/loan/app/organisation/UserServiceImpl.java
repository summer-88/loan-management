package com.lipalater.loan.app.organisation;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.api.organization.UserService;
import com.lipalater.loan.app.authentication.CustomUser;
import com.lipalater.loan.app.organisation.executor.UserDeleteCmdExe;
import com.lipalater.loan.app.organisation.executor.UserSaveCmdExe;
import com.lipalater.loan.app.organisation.executor.query.UserQueryExecutor;
import com.lipalater.loan.domain.common.cache.CacheUser;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.organisation.enums.UserStatus;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.user.UserChangePasswordCmd;
import com.lipalater.loan.dto.organization.user.UserCheckOTPCmd;
import com.lipalater.loan.dto.organization.user.UserDTO;
import com.lipalater.loan.dto.organization.user.UserDetailDTO;
import com.lipalater.loan.dto.organization.user.UserListQry;
import com.lipalater.loan.dto.organization.user.UserSaveCmd;
import com.lipalater.loan.dto.organization.user.UserSendOTPCmd;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.organisation.mapper.UserMapper;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.validator.internal.constraintvalidators.hv.EmailValidator;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@RequiredArgsConstructor
@Service("userDetailsService")
public class UserServiceImpl implements UserService, UserDetailsService {

  private final UserQueryExecutor userQueryExecutor;

  private final UserSaveCmdExe userSaveCmdExe;

  private final UserMapper userMapper;

  private final UserIdNameHandler userIdNameHandler;

  private final UserDeleteCmdExe userDeleteCmdExe;

  private final UserRepository userRepository;

  private final CacheUser cacheUser;

  @Override
  @Transactional
  public UserDetails loadUserByUsername(final String login) throws UsernameNotFoundException {
    log.debug("Authenticating user '{}'", login);
    User user;
    if (new EmailValidator().isValid(login, null)) {
      user = cacheUser.getUserByEmail(login);
    } else {
      if (login.equals("admin")) {
        user = userRepository.findByUserName(login)
            .orElseThrow(() -> new UsernameNotFoundException(
                "User with username " + login + " was not found in the database"));
      } else {
        throw new BizException("Only email can login");
      }
    }
    Assert.isTrue(user.getStatus().equals(UserStatus.ACTIVE), "User is not active");
    return new CustomUser(user);
  }

  @Override
  public SingleResponse<UserDTO> findUserByUserName(String userName) {
    return SingleResponse.of(
        setName(userMapper.toDTO(userQueryExecutor.getUserByUserName(userName))));
  }

  @Override
  public SingleResponse<UserDTO> findUserByEmail(String email) {
    return SingleResponse.of(setName(userMapper.toDTO(userQueryExecutor.getUserByEmail(email))));
  }

  @Override
  public SingleResponse<UserDetailDTO> findUserById(Long id) {
    return SingleResponse.of(setDetailName(userMapper.toDetail(userQueryExecutor.getUserById(id))));
  }

  @Override
  public SingleResponse<Result> saveUser(UserSaveCmd userSaveCmd) {
    return SingleResponse.of(
        Result.builder().resourceId(userSaveCmdExe.execute(userSaveCmd).getId()).build());
  }

  @Override
  public SingleResponse<Result> deleteById(Long id) {
    return SingleResponse.of(Result.builder().resourceId(userDeleteCmdExe.execute(id)).build());
  }

  @Override
  public SingleResponse<Result> reset(Long id, String newPassword) {
    return SingleResponse.of(
        Result.builder().resourceId(userSaveCmdExe.resetExecute(id, newPassword).getId()).build());
  }

  @Override
  public PageResponse<UserDetailDTO> page(UserListQry userListQry) {
    PageResponse<User> pageResponse = userQueryExecutor.page(userListQry);
    return PageResponse.of(
        userMapper.toDetailList(pageResponse.getData()).stream().map(this::setDetailName).toList(),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }

  @Override
  public String sendEmailOTP(UserSendOTPCmd userOTPCmd) {
    return userSaveCmdExe.sendEmailOTP(userOTPCmd);
  }

  @Override
  public void checkEmailOTP(UserCheckOTPCmd userCheckOTPCmd) {
    userSaveCmdExe.checkEmailOTP(userCheckOTPCmd);
  }

  @Override
  public SingleResponse<Result> changePassword(UserChangePasswordCmd userChangePasswordCmd) {
    return SingleResponse.of(Result.builder()
        .resourceId(userSaveCmdExe.changePassword(userChangePasswordCmd).getId()).build());
  }

  // 由于循环依赖，不能在UserMapper中注入UserIdNameHandler，所以在这里处理
  private UserDTO setName(UserDTO userDTO) {
    userDTO = Optional.ofNullable(userDTO)
        .orElseThrow(() -> new NotFoundException("User not found"));

    userDTO.setCreatedBy(userIdNameHandler.getUserName(
        Optional.ofNullable(userDTO.getCreatedBy()).map(Long::parseLong).orElse(null)));
    userDTO.setUpdatedBy(userIdNameHandler.getUserName(
        Optional.ofNullable(userDTO.getUpdatedBy()).map(Long::parseLong).orElse(null)));
    userDTO.getOffice().setCreatedBy(userIdNameHandler.getUserName(
        Optional.ofNullable(userDTO.getOffice().getCreatedBy()).map(Long::parseLong).orElse(null)));
    userDTO.getOffice().setUpdatedBy(userIdNameHandler.getUserName(
        Optional.ofNullable(userDTO.getOffice().getUpdatedBy()).map(Long::parseLong).orElse(null)));

    if (userDTO.getStaff() != null) {
      userDTO.getStaff().setCreatedBy(userIdNameHandler.getUserName(
          Optional.ofNullable(userDTO.getStaff().getCreatedBy()).map(Long::parseLong)
              .orElse(null)));
      userDTO.getStaff().setUpdatedBy(userIdNameHandler.getUserName(
          Optional.ofNullable(userDTO.getStaff().getUpdatedBy()).map(Long::parseLong)
              .orElse(null)));
      userDTO.getStaff().getOffice().setCreatedBy(userIdNameHandler.getUserName(
          Optional.ofNullable(userDTO.getStaff().getOffice().getCreatedBy()).map(Long::parseLong)
              .orElse(null)));
      userDTO.getStaff().getOffice().setUpdatedBy(userIdNameHandler.getUserName(
          Optional.ofNullable(userDTO.getStaff().getOffice().getUpdatedBy()).map(Long::parseLong)
              .orElse(null)));
    }

    return userDTO;
  }

  private UserDetailDTO setDetailName(UserDetailDTO userDetailDTO) {
    setName(userDetailDTO);
    userDetailDTO.getRoles().forEach(r -> {
      r.setCreatedBy(userIdNameHandler.getUserName(
          Optional.ofNullable(r.getCreatedBy()).map(Long::parseLong).orElse(null)));
      r.setUpdatedBy(userIdNameHandler.getUserName(
          Optional.ofNullable(r.getUpdatedBy()).map(Long::parseLong).orElse(null)));
      r.setStatus(CharSequenceUtil.upperFirst(r.getStatus().toLowerCase()));
    });

    return userDetailDTO;
  }

}
