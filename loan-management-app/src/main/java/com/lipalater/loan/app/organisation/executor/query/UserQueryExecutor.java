package com.lipalater.loan.app.organisation.executor.query;

import com.lipalater.loan.domain.organisation.handler.UserQueryHandler;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.dto.data.UserDTO;
import com.lipalater.loan.infrastracture.organisation.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserQueryExecutor {

    private final UserQueryHandler userQueryHandler;

    private final UserMapper userMapper;

    public UserDTO getUserByEmail(String email) {
        User user = userQueryHandler.findByEmail(email);
        return userMapper.toDTO(user);
    }

}
