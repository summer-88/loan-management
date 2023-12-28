package com.lipalater.loan.app.accounting.executor.query;

import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.accounting.journal.JournalEntryListQry;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JournalEntryQueryExecutor {

  private final JournalEntryRepository journalEntryRepository;

  public JournalEntry find(Long id) {
    return journalEntryRepository.find(id)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.JOURNAL_ENTRY, id));
  }

  public PageResponse<JournalEntry> page(JournalEntryListQry journalEntryListQry) {
    return journalEntryRepository.getPage(journalEntryListQry);
  }
}
