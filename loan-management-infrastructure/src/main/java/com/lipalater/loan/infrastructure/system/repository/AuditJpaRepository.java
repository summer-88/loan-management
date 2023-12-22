package com.lipalater.loan.infrastructure.system.repository;

import com.lipalater.loan.infrastructure.system.entity.AuditEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditJpaRepository extends JpaRepository<AuditEntity, Long> {

}