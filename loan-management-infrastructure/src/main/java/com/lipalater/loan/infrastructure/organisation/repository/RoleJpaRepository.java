package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.infrastructure.organisation.entity.RoleEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface RoleJpaRepository extends JpaRepository<RoleEntity, Long>,
    JpaSpecificationExecutor<RoleEntity> {

  Optional<RoleEntity> findByNameIgnoreCase(String name);
}