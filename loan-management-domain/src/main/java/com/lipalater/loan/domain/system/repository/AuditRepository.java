package com.lipalater.loan.domain.system.repository;

import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.domain.system.model.Audit;
import com.lipalater.loan.dto.data.EntityName;
import java.util.List;

public interface AuditRepository extends BaseRepository<Audit, Long> {

  List<Audit> findByLoanIdAndEntityName(Long loanId, EntityName entityName);
}
