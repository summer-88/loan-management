package com.lipalater.loan.web.organization;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.api.organization.UserService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.user.UserAddCmd;
import com.lipalater.loan.dto.organization.user.UserChangePasswordCmd;
import com.lipalater.loan.dto.organization.user.UserCheckOTPCmd;
import com.lipalater.loan.dto.organization.user.UserDetailDTO;
import com.lipalater.loan.dto.organization.user.UserListQry;
import com.lipalater.loan.dto.organization.user.UserSaveCmd;
import com.lipalater.loan.dto.organization.user.UserSendOTPCmd;
import com.lipalater.loan.dto.shared.IdCmd;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.shared.Update;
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

  @PostMapping(value = "")
  @Operation(summary = "addUser")
  public SingleResponse<Result> addUser(@RequestBody @Validated UserAddCmd userAddCmd) {
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    userAddCmd.setPassword(encoder.encode(userAddCmd.getPassword()));

    return userService.saveUser(userAddCmd);
  }

  @PutMapping(value = "")
  @Operation(summary = "editUser")
  public SingleResponse<Result> editUser(
      @RequestBody @Validated({Update.class}) UserSaveCmd userSaveCmd) {
    if (CharSequenceUtil.isNotBlank(userSaveCmd.getPassword())) {
      BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
      userSaveCmd.setPassword(encoder.encode(userSaveCmd.getPassword()));
    }

    return userService.saveUser(userSaveCmd);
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

  @PostMapping(value = "/reset")
  @Operation(summary = "resetPassword")
  public SingleResponse<Result> resetPassword(@RequestBody @Validated IdCmd idCmd) {
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    return userService.reset(idCmd.getId(), encoder.encode(defaultPassword));
  }

  @GetMapping(value = "")
  @Operation(summary = "getUserPage")
  public PageResponse<UserDetailDTO> getUserPage(UserListQry userListQry) {
    return userService.page(userListQry);
  }

  @PostMapping(value = "/sendEmailOTP")
  @Operation(summary = "sendEmailOTP")
  public SingleResponse<String> sendEmailOTP(@RequestBody @Validated UserSendOTPCmd userOTPCmd) {
    String otp = userService.sendEmailOTP(userOTPCmd);
    emailUtil.sendEmail(userOTPCmd.getEmail(), "Loans OTP", otp);
    return SingleResponse.of("OTP sent successfully");
  }

  @PostMapping(value = "/checkEmailOTP")
  @Operation(summary = "checkEmailOTP")
  public SingleResponse<String> checkEmailOTP(
      @RequestBody @Validated UserCheckOTPCmd userCheckOTPCmd) {
    userService.checkEmailOTP(userCheckOTPCmd);
    return SingleResponse.of("Check successfully");
  }

  @PutMapping(value = "/changePassword")
  @Operation(summary = "changePassword")
  public SingleResponse<Result> changePassword(
      @RequestBody @Validated UserChangePasswordCmd userChangePasswordCmd) {
    return userService.changePassword(userChangePasswordCmd);
  }
}
