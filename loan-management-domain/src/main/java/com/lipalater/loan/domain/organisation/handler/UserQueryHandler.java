package com.lipalater.loan.domain.organisation.handler;

import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.dto.organization.user.UserListQry;
import com.lipalater.loan.dto.shared.PageResponse;

public interface UserQueryHandler {

    User findByEmail(String email);

    User findByUserName(String userName);

    User findById(Integer id);

    PageResponse<User> findAll(UserListQry userListQry);
}
