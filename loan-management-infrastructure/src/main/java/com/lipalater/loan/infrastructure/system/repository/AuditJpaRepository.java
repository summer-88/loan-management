package com.lipalater.loan.infrastructure.system.repository;

import com.lipalater.loan.domain.system.model.Audit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditJpaRepository extends JpaRepository<Audit, Long> {

}