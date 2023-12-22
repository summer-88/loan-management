package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.infrastructure.organisation.entity.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionJpaRepository extends JpaRepository<PermissionEntity, Long> {

}