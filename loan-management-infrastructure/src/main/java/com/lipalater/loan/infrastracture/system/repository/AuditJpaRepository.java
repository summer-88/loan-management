package com.lipalater.loan.infrastracture.system.repository;

import com.lipalater.loan.infrastracture.system.entity.AuditEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditJpaRepository extends JpaRepository<AuditEntity, Integer> {

}