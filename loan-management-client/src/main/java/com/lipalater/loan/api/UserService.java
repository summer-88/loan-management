package com.lipalater.loan.api;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.data.StringResult;
import com.lipalater.loan.dto.data.UserDTO;
import com.lipalater.loan.dto.organization.user.UserListQry;
import com.lipalater.loan.dto.organization.user.UserSaveCmd;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface UserService {

    SingleResponse<UserDTO> findUserByUserName(String userName);

    SingleResponse<UserDTO> findUserByEmail(String email);

    SingleResponse<UserDTO> findUserById(Integer id);

    SingleResponse<UserDTO> saveUser(UserSaveCmd userAddCmd);

    SingleResponse<StringResult> deleteByIds(String ids);

    SingleResponse<Result> reset(Integer id, String newPassword);

    PageResponse<UserDTO> list(UserListQry userListQry);
}
