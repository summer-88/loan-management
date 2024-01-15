package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.domain.organisation.model.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface UserJpaRepository extends JpaRepository<User, Long>,
    JpaSpecificationExecutor<User> {

  Optional<User> findByEmailIgnoreCase(String email);

  Optional<User> findByUserNameIgnoreCase(String userName);

}