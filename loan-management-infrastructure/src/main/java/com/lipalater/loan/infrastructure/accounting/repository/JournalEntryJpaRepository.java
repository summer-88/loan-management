package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.infrastructure.accounting.entity.GLAccountEntity;
import com.lipalater.loan.infrastructure.accounting.entity.JournalEntryEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface JournalEntryJpaRepository extends JpaRepository<JournalEntryEntity, Long>,
    JpaSpecificationExecutor<JournalEntryEntity> {

  List<JournalEntryEntity> findByTransactionIdAndReversedAndManualEntry(String transactionId,
      Boolean reversed, Boolean manualEntry);

  Boolean existsByGlAccountNot(GLAccountEntity glAccount);

  List<JournalEntryEntity> findByOfficeAndGlAccountAndReversed(Office office, GLAccount glAccount,
      Boolean reversed);
}