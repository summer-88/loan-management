package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.domain.organisation.model.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRoleJpaRepository extends JpaRepository<UserRole, Long> {

  void deleteByUser_Id(Long userId);

  boolean existsByRole_Id(Long roleId);

}
