package com.lipalater.loan.app.system.executor;

import com.lipalater.loan.domain.system.model.Audit;
import com.lipalater.loan.domain.system.repository.AuditRepository;
import com.lipalater.loan.dto.data.EntityName;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuditQueryExecutor {

  private final AuditRepository auditRepository;

  public List<Audit> findByLoanIdAndEntityName(Long loanId, EntityName entityName) {
    return auditRepository.findByLoanIdAndEntityName(loanId, entityName);
  }
}
