package com.lipalater.loan.app.organisation;

import com.lipalater.loan.api.UserService;
import com.lipalater.loan.app.organisation.executor.UserAddCmdExe;
import com.lipalater.loan.app.organisation.executor.query.UserQueryExecutor;
import com.lipalater.loan.dto.UserAddCmd;
import com.lipalater.loan.dto.data.UserDTO;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.organisation.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserQueryExecutor userQueryExecutor;

    private final UserAddCmdExe userAddCmdExe;

    private final UserMapper userMapper;

    @Override
    public SingleResponse<UserDTO> findUserByUserName(String userName) {
        return SingleResponse.of(userMapper.toDTO(userQueryExecutor.getUserByUserName(userName)));
    }

    @Override
    public SingleResponse<UserDTO> findUserByEmail(String email) {
        return SingleResponse.of(userMapper.toDTO(userQueryExecutor.getUserByEmail(email)));
    }

    @Override
    public SingleResponse<UserDTO> singUp(UserAddCmd userAddCmd) {
        return SingleResponse.of(userMapper.toDTO(userAddCmdExe.execute(userAddCmd)));
    }

}
