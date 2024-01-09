package com.lipalater.loan.web.organization;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.api.organization.UserService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.user.PostCheckEmailOTPRequest;
import com.lipalater.loan.dto.organization.user.PostSendOTPRequest;
import com.lipalater.loan.dto.organization.user.PostUserRequest;
import com.lipalater.loan.dto.organization.user.PutUserChangePasswordRequest;
import com.lipalater.loan.dto.organization.user.PutUserRequest;
import com.lipalater.loan.dto.organization.user.UserDetailDTO;
import com.lipalater.loan.dto.organization.user.UserListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.util.email.EmailUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Users", description = "Users are used to model staff members. At present the key role of significance is whether this staff member is a loan officer or not.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/user")
public class UserController {

  private final UserService userService;
  private final EmailUtil emailUtil;
  @Value("${user.default-password}")
  private String defaultPassword;

  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  @Operation(summary = "createUser")
  public SingleResponse<Result> createUser(
      @RequestBody @Validated PostUserRequest postUserRequest) {
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    postUserRequest.setPassword(encoder.encode(postUserRequest.getPassword()));

    return userService.createUser(postUserRequest);
  }

  @PutMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  @Operation(summary = "updateUser")
  public SingleResponse<Result> updateUser(@PathVariable("id") Long id,
      @RequestBody @Validated PutUserRequest putUserRequest) {
    if (CharSequenceUtil.isNotBlank(putUserRequest.getPassword())) {
      BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
      putUserRequest.setPassword(encoder.encode(putUserRequest.getPassword()));
    }

    return userService.updateUser(id, putUserRequest);
  }

  @GetMapping(value = "/{id}")
  @Operation(summary = "getUserDetail")
  public SingleResponse<UserDetailDTO> getUserDetail(@PathVariable("id") Long id) {
    return userService.findUserById(id);
  }

  @DeleteMapping(value = "/{id}")
  @Operation(summary = "deleteUser")
  public SingleResponse<Result> deleteUser(@PathVariable("id") Long id) {
    return userService.deleteById(id);
  }

  @PutMapping(value = "/reset/{id}")
  @Operation(summary = "resetPassword")
  public SingleResponse<Result> resetPassword(@PathVariable("id") Long id) {
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    return userService.reset(id, encoder.encode(defaultPassword));
  }

  @GetMapping(value = "")
  @Operation(summary = "getUserPage")
  public PageResponse<UserDetailDTO> getUserPage(UserListQry userListQry) {
    return userService.page(userListQry);
  }

  @PostMapping(value = "/sendEmailOTP")
  @Operation(summary = "sendEmailOTP")
  public SingleResponse<String> sendEmailOTP(
      @RequestBody @Validated PostSendOTPRequest postSendOTPRequest) {
    String otp = userService.sendEmailOTP(postSendOTPRequest);
    emailUtil.sendEmail(postSendOTPRequest.getEmail(), "Loans OTP", otp);
    return SingleResponse.of("OTP sent successfully");
  }

  @PostMapping(value = "/checkEmailOTP")
  @Operation(summary = "checkEmailOTP")
  public SingleResponse<String> checkEmailOTP(
      @RequestBody @Validated PostCheckEmailOTPRequest postCheckEmailOTPRequest) {
    userService.checkEmailOTP(postCheckEmailOTPRequest);
    return SingleResponse.of("Check successfully");
  }

  @PutMapping(value = "/changePassword")
  @Operation(summary = "changePassword")
  public SingleResponse<Result> changePassword(
      @RequestBody @Validated PutUserChangePasswordRequest putUserChangePasswordRequest) {
    return userService.changePassword(putUserChangePasswordRequest);
  }
}
