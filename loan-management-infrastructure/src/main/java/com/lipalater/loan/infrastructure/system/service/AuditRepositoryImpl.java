package com.lipalater.loan.infrastructure.system.service;

import com.lipalater.loan.domain.system.model.Audit;
import com.lipalater.loan.domain.system.repository.AuditRepository;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.infrastructure.system.repository.AuditJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class AuditRepositoryImpl implements AuditRepository {

  private final AuditJpaRepository auditJpaRepository;

  @Override
  public Audit save(Audit audit) {
    return auditJpaRepository.save(audit);
  }

  @Override
  public Optional<Audit> find(Long id) {
    return auditJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }

  @Override
  public List<Audit> findByLoanIdAndEntityName(Long loanId, EntityName entityName) {
    return auditJpaRepository.findByLoanIdAndEntityName(loanId, entityName);
  }
}
