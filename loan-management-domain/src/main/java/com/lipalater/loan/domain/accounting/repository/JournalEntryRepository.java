package com.lipalater.loan.domain.accounting.repository;

import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.accounting.journal.JournalEntryListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;

public interface JournalEntryRepository extends BaseRepository<JournalEntry, Long> {

  List<JournalEntry> saveAll(List<JournalEntry> journalEntries);

  PageResponse<JournalEntry> getPage(JournalEntryListQry journalEntryListQry);

  List<JournalEntry> findByTransactionIdAndReversedAndManualEntry(String transactionId,
      Boolean reversed, Boolean manualEntry);

  Boolean existsByGlAccountNot(GLAccount glAccount);

  Boolean existsByGlAccount(GLAccount glAccount);

  List<JournalEntry> findByOfficeAndGlAccountAndReversed(Office office, GLAccount glAccount,
      Boolean reversed);

  JournalEntry findFirstByOfficeAndGlAccountAndCurrencyCodeOrderByIdDesc(Office office,
      GLAccount glAccount, String currencyCode);

  JournalEntry findFirstByOfficeAndGlAccountOrderByIdDesc(Office office, GLAccount glAccount);

  List<JournalEntry> findByOfficeAndTransactionIdAndCurrencyCode(Office office,
      String transactionId, String currencyCode);

  List<JournalEntry> findByOfficeAndTransactionId(Office office, String transactionId);
}
