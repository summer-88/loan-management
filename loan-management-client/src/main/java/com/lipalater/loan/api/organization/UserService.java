package com.lipalater.loan.api.organization;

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

public interface UserService {

  SingleResponse<UserDTO> findUserByUserName(String userName);

  SingleResponse<UserDTO> findUserByEmail(String email);

  SingleResponse<UserDetailDTO> findUserById(Long id);

  SingleResponse<Result> saveUser(UserSaveCmd userAddCmd);

  SingleResponse<Result> deleteById(Long id);

  SingleResponse<Result> reset(Long id, String newPassword);

  PageResponse<UserDetailDTO> page(UserListQry userListQry);

  String sendEmailOTP(UserSendOTPCmd userOTPCmd);

  void checkEmailOTP(UserCheckOTPCmd userCheckOTPCmd);

  SingleResponse<Result> changePassword(UserChangePasswordCmd userChangePasswordCmd);
}
