package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.infrastructure.organisation.entity.UserEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface UserJpaRepository extends JpaRepository<UserEntity, Long>,
    JpaSpecificationExecutor<UserEntity> {

  Optional<UserEntity> findByEmailIgnoreCase(String email);

  Optional<UserEntity> findByUserNameIgnoreCase(String userName);

  Optional<UserEntity> findById(Long id);
}