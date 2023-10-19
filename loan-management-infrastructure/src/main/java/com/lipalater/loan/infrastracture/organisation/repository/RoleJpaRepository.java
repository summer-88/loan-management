package com.lipalater.loan.infrastracture.organisation.repository;

import com.lipalater.loan.infrastracture.organisation.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleJpaRepository extends JpaRepository<RoleEntity, Integer> {
}