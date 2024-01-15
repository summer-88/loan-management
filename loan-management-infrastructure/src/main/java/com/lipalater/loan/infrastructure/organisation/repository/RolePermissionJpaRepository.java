package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.domain.organisation.model.RolePermission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolePermissionJpaRepository extends JpaRepository<RolePermission, Long> {

  void deleteByRoleId(Long roleId);
}
