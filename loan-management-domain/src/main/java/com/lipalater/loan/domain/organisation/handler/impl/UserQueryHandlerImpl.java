package com.lipalater.loan.domain.organisation.handler.impl;

import com.lipalater.loan.domain.organisation.handler.UserQueryHandler;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.dto.organization.user.UserListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserQueryHandlerImpl implements UserQueryHandler {

    private final UserRepository userRepository;

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    @Override
    public User findByUserName(String userName) {
        return userRepository.findByUserName(userName).orElse(null);
    }

    @Override
    public User findById(Integer id) {
        return userRepository.find(id).orElse(null);
    }

    @Override
    public PageResponse<User> findAll(UserListQry userListQry) {
        return userRepository.findAll(userListQry);
    }
}
