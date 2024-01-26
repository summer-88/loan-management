package com.lipalater.loan.api.organization;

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

public interface UserService {

  SingleResponse<UserDetailDTO> findUserById(Long id);

  SingleResponse<Result> createUser(PostUserRequest postUserRequest);

  SingleResponse<Result> updateUser(Long id, PutUserRequest putUserRequest);

  SingleResponse<Result> deleteById(Long id);

  SingleResponse<Result> reset(Long id, String newPassword);

  PageResponse<UserDetailDTO> page(UserListQry userListQry);

  SingleResponse<String> sendEmailOTP(PostSendOTPRequest postSendOTPRequest);

  SingleResponse<String> checkEmailOTP(PostCheckEmailOTPRequest postCheckEmailOTPRequest);

  SingleResponse<Result> changePassword(PutUserChangePasswordRequest putUserChangePasswordRequest);
}
