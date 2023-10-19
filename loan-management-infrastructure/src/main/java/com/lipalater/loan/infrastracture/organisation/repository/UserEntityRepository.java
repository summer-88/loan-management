package com.lipalater.loan.infrastracture.organisation.repository;

import com.lipalater.loan.infrastracture.organisation.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserEntityRepository extends JpaRepository<UserEntity, Integer> {
}