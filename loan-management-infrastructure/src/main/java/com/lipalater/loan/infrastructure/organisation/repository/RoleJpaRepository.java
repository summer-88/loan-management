package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.domain.organisation.model.Role;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface RoleJpaRepository extends JpaRepository<Role, Long>,
    JpaSpecificationExecutor<Role> {

  Optional<Role> findByNameIgnoreCase(String name);
}