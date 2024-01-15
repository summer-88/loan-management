package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.organisation.model.Office;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface JournalEntryJpaRepository extends JpaRepository<JournalEntry, Long>,
    JpaSpecificationExecutor<JournalEntry> {

  List<JournalEntry> findByTransactionIdAndReversedAndManualEntry(String transactionId,
      Boolean reversed, Boolean manualEntry);

  Boolean existsByGlAccountNot(GLAccount glAccount);

  Boolean existsByGlAccount(GLAccount glAccount);

  List<JournalEntry> findByOfficeAndGlAccountAndReversed(Office office,
      GLAccount glAccount,
      Boolean reversed);

  JournalEntry findFirstByOfficeAndGlAccountAndCurrencyCodeOrderByIdDesc(Office office,
      GLAccount glAccount, String currencyCode);

  JournalEntry findFirstByOfficeAndGlAccountOrderByIdDesc(Office office,
      GLAccount glAccount);

  List<JournalEntry> findByOfficeAndTransactionIdAndCurrencyCode(Office office,
      String transactionId, String currencyCode);

  List<JournalEntry> findByOfficeAndTransactionId(Office office, String transactionId);
}