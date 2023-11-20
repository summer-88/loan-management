package com.lipalater.loan.app.organisation;

import com.lipalater.loan.api.UserService;
import com.lipalater.loan.app.organisation.executor.UserDeleteCmdExe;
import com.lipalater.loan.app.organisation.executor.UserSaveCmdExe;
import com.lipalater.loan.app.organisation.executor.query.UserQueryExecutor;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.data.UserDTO;
import com.lipalater.loan.dto.organization.user.UserSaveCmd;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.organisation.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserQueryExecutor userQueryExecutor;

    private final UserSaveCmdExe userSaveCmdExe;

    private final UserMapper userMapper;

    private final UserIdNameHandler userIdNameHandler;

    private final UserDeleteCmdExe userDeleteCmdExe;

    @Override
    public SingleResponse<UserDTO> findUserByUserName(String userName) {
        return SingleResponse.of(setName(userMapper.toDTO(userQueryExecutor.getUserByUserName(userName))));
    }

    @Override
    public SingleResponse<UserDTO> findUserByEmail(String email) {
        return SingleResponse.of(setName(userMapper.toDTO(userQueryExecutor.getUserByEmail(email))));
    }

    @Override
    public SingleResponse<UserDTO> findUserById(Integer id) {
        return SingleResponse.of(setName(userMapper.toDTO(userQueryExecutor.getUserById(id))));
    }

    @Override
    public SingleResponse<UserDTO> saveUser(UserSaveCmd userSaveCmd) {
        return SingleResponse.of(setName(userMapper.toDTO(userSaveCmdExe.execute(userSaveCmd))));
    }

    @Override
    public SingleResponse<Result> delete(Integer id) {
        return SingleResponse.of(Result.builder().resourceId(userDeleteCmdExe.execute(id)).build());
    }

    @Override
    public SingleResponse<Result> reset(Integer id, String newPassword) {
        return SingleResponse.of(Result.builder().resourceId(userSaveCmdExe.resetExecute(id, newPassword).getId()).build());
    }

    // 由于循环依赖，不能在UserMapper中注入UserIdNameHandler，所以在这里处理
    private UserDTO setName(UserDTO userDTO) {
        userDTO.setCreatedBy(userIdNameHandler.getUserName(Optional.ofNullable(userDTO.getCreatedBy()).map(Integer::parseInt).orElse(null)));
        userDTO.setUpdatedBy(userIdNameHandler.getUserName(Optional.ofNullable(userDTO.getUpdatedBy()).map(Integer::parseInt).orElse(null)));
        return userDTO;
    }
}
