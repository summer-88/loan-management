package com.lipalater.loan.app.organisation;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.api.organization.UserService;
import com.lipalater.loan.app.authentication.CustomUser;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.organisation.command.ChangeUserPasswordCommand;
import com.lipalater.loan.app.organisation.command.CheckEmailOTPCommand;
import com.lipalater.loan.app.organisation.command.CreateUserCommand;
import com.lipalater.loan.app.organisation.command.DeleteUserCommand;
import com.lipalater.loan.app.organisation.command.ResetUserPasswordCommand;
import com.lipalater.loan.app.organisation.command.SendOTPCommand;
import com.lipalater.loan.app.organisation.command.UpdateUserCommand;
import com.lipalater.loan.app.organisation.executor.UserSaveCmdExe;
import com.lipalater.loan.app.organisation.executor.query.UserQueryExecutor;
import com.lipalater.loan.domain.common.cache.CacheUser;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.organisation.enums.UserStatus;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.user.PostCheckEmailOTPRequest;
import com.lipalater.loan.dto.organization.user.PostSendOTPRequest;
import com.lipalater.loan.dto.organization.user.PostUserRequest;
import com.lipalater.loan.dto.organization.user.PutUserChangePasswordRequest;
import com.lipalater.loan.dto.organization.user.PutUserRequest;
import com.lipalater.loan.dto.organization.user.UserDTO;
import com.lipalater.loan.dto.organization.user.UserDetailDTO;
import com.lipalater.loan.dto.organization.user.UserListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.UserMapper;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.validator.internal.constraintvalidators.hv.EmailValidator;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service("userDetailsService")
public class UserServiceImpl implements UserService, UserDetailsService {

  private final UserQueryExecutor userQueryExecutor;

  private final UserSaveCmdExe userSaveCmdExe;

  private final UserMapper userMapper;

  private final UserIdNameHandler userIdNameHandler;

  private final CacheUser cacheUser;

  private final SynchronousCommandProcessingService<CreateUserCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdateUserCommand, Result> update;

  private final SynchronousCommandProcessingService<DeleteUserCommand, Result> delete;

  private final SynchronousCommandProcessingService<ResetUserPasswordCommand, Result> resetUserPassword;

  private final SynchronousCommandProcessingService<SendOTPCommand, Result> sendOTP;

  private final SynchronousCommandProcessingService<CheckEmailOTPCommand, Result> checkEmailOTP;

  private final SynchronousCommandProcessingService<ChangeUserPasswordCommand, Result> changePassword;

  @Override
  public UserDetails loadUserByUsername(final String login) throws UsernameNotFoundException {
    log.debug("Authenticating user '{}'", login);
    User user;
    cacheUser.evictCacheByEmail(login);
    if (new EmailValidator().isValid(login, null) || (login.equals("admin"))) {
      user = cacheUser.getUserByEmail(login);
    } else {
      throw new BizException("Only email can login");
    }
    Assert.isTrue(user.getStatus().equals(UserStatus.ACTIVE), "User is not active");
    return new CustomUser(user);
  }

  @Override
  public SingleResponse<UserDetailDTO> findUserById(Long id) {
    return SingleResponse.of(setDetailName(userMapper.toDetail(userQueryExecutor.getUserById(id))));
  }

  @Override
  public SingleResponse<Result> createUser(PostUserRequest postUserRequest) {
    return create.processAndLogCommand(
        new CreateUserCommand(postUserRequest));
  }

  @Override
  public SingleResponse<Result> updateUser(Long id, PutUserRequest putUserRequest) {
    return update.processAndLogCommand(
        new UpdateUserCommand(id, putUserRequest));
  }

  @Override
  public SingleResponse<Result> deleteById(Long id) {
    return delete.processAndLogCommand(new DeleteUserCommand(id));
  }

  @Override
  public SingleResponse<Result> reset(Long id, String newPassword) {
    return resetUserPassword.processAndLogCommand(
        new ResetUserPasswordCommand(id, newPassword));
  }

  @Override
  public PageResponse<UserDetailDTO> page(UserListQry userListQry) {
    PageResponse<User> pageResponse = userQueryExecutor.page(userListQry);
    return PageResponse.of(
        userMapper.toDetailList(pageResponse.getData()).stream().map(this::setDetailName).toList(),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }

  @Override
  public String sendEmailOTP(PostSendOTPRequest postSendOTPRequest) {
    return sendOTP.processAndLogCommand(
        new SendOTPCommand(postSendOTPRequest.getEmail())).getData().toString();
  }

  @Override
  public void checkEmailOTP(PostCheckEmailOTPRequest postCheckEmailOTPRequest) {
    checkEmailOTP.processAndLogCommand(
        new CheckEmailOTPCommand(postCheckEmailOTPRequest.getEmail(),
            postCheckEmailOTPRequest.getOtp()));
  }

  @Override
  public SingleResponse<Result> changePassword(
      PutUserChangePasswordRequest putUserChangePasswordRequest) {
    return changePassword.processAndLogCommand(
        new ChangeUserPasswordCommand(putUserChangePasswordRequest));
  }

  // 由于循环依赖，不能在UserMapper中注入UserIdNameHandler，所以在这里处理
  private void setName(UserDTO userDTO) {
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
