package com.lipalater.loan.app.organisation;

import com.lipalater.loan.api.UserService;
import com.lipalater.loan.app.organisation.executor.query.UserQueryExecutor;
import com.lipalater.loan.dto.data.UserDTO;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserQueryExecutor userQueryExecutor;

    @Override
    public SingleResponse<UserDTO> findUserByEmail(String email) {
        return SingleResponse.of(userQueryExecutor.getUserByEmail(email));
    }

}
