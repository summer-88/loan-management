package com.lipalater.loan.infrastracture.organisation.repository;

import com.lipalater.loan.infrastracture.organisation.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface RoleJpaRepository extends JpaRepository<RoleEntity, Integer>, JpaSpecificationExecutor<RoleEntity> {
    Optional<RoleEntity> findByNameIgnoreCase(String name);
}