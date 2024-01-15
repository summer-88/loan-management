package com.lipalater.loan.infrastructure.system.repository;

import com.lipalater.loan.domain.system.model.Audit;
import com.lipalater.loan.dto.data.EntityName;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditJpaRepository extends JpaRepository<Audit, Long> {

  List<Audit> findByLoanIdAndEntityName(Long loanId, EntityName entityName);
}