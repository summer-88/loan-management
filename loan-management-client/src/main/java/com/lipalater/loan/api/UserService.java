package com.lipalater.loan.api;

import com.lipalater.loan.dto.organization.user.UserSaveCmd;
import com.lipalater.loan.dto.data.UserDTO;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface UserService {

    SingleResponse<UserDTO> findUserByUserName(String userName);

    SingleResponse<UserDTO> findUserByEmail(String email);

    SingleResponse<UserDTO> saveUser(UserSaveCmd userAddCmd);
}
