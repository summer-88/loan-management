package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.infrastructure.accounting.entity.GLAccountEntity;
import com.lipalater.loan.infrastructure.accounting.entity.JournalEntryEntity;
import com.lipalater.loan.infrastructure.organisation.entity.OfficeEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface JournalEntryJpaRepository extends JpaRepository<JournalEntryEntity, Long>,
    JpaSpecificationExecutor<JournalEntryEntity> {

  List<JournalEntryEntity> findByTransactionIdAndReversedAndManualEntry(String transactionId,
      Boolean reversed, Boolean manualEntry);

  Boolean existsByGlAccountNot(GLAccountEntity glAccount);

  Boolean existsByGlAccount(GLAccountEntity glAccount);

  List<JournalEntryEntity> findByOfficeAndGlAccountAndReversed(OfficeEntity office,
      GLAccountEntity glAccount,
      Boolean reversed);

  JournalEntryEntity findFirstByOfficeAndGlAccountAndCurrencyCodeOrderByIdDesc(OfficeEntity office,
      GLAccountEntity glAccount, String currencyCode);

  JournalEntryEntity findFirstByOfficeAndGlAccountOrderByIdDesc(OfficeEntity office,
      GLAccountEntity glAccount);

  List<JournalEntryEntity> findByOfficeAndTransactionIdAndCurrencyCode(OfficeEntity office,
      String transactionId, String currencyCode);

  List<JournalEntryEntity> findByOfficeAndTransactionId(OfficeEntity office, String transactionId);
}