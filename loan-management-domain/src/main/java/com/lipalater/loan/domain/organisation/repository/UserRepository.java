package com.lipalater.loan.domain.organisation.repository;

import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.shared.BaseRepository;

public interface UserRepository extends BaseRepository<User,Integer> {

    User findByEmail(String email);

}
