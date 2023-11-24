package com.lipalater.loan.infrastracture.organisation.repository;

import com.lipalater.loan.infrastracture.organisation.entity.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionJpaRepository extends JpaRepository<PermissionEntity, Integer> {

}