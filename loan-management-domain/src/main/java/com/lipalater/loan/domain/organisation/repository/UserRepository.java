package com.lipalater.loan.domain.organisation.repository;

import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.organization.user.UserListQry;
import com.lipalater.loan.dto.shared.PageResponse;

import java.util.Optional;

public interface UserRepository extends BaseRepository<User,Integer> {

    Optional<User> findByEmail(String email);

    Optional<User> findByUserName(String userName);

    void deleteByIds(String ids);

    PageResponse<User> findAll(UserListQry userListQry);
}
