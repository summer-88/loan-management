package com.lipalater.loan.infrastracture.organisation.repository;

import com.lipalater.loan.infrastracture.organisation.entity.UserEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface UserJpaRepository extends JpaRepository<UserEntity, Integer>,
    JpaSpecificationExecutor<UserEntity> {

  Optional<UserEntity> findByEmailIgnoreCase(String email);

  Optional<UserEntity> findByUserNameIgnoreCase(String userName);

  Optional<UserEntity> findById(Integer id);
}