package com.lipalater.loan.app.organisation.executor.query;

import com.lipalater.loan.domain.organisation.handler.UserQueryHandler;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.dto.organization.user.UserListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserQueryExecutor {

    private final UserQueryHandler userQueryHandler;

    public User getUserByEmail(String email) {
        return userQueryHandler.findByEmail(email);
    }

    public User getUserByUserName(String userName) {
        return userQueryHandler.findByUserName(userName);
    }

    public User getUserById(Integer id) {
        return userQueryHandler.findById(id);
    }

    public PageResponse<User> list(UserListQry userListQry) {
        return userQueryHandler.findAll(userListQry);
    }
}
