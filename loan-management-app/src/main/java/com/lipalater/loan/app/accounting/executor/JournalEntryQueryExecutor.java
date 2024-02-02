package com.lipalater.loan.app.accounting.executor;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.transaction.repository.LoanTransactionRepository;
import com.lipalater.loan.dto.accounting.journal.JournalEntryListQry;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JournalEntryQueryExecutor {

  private final JournalEntryRepository journalEntryRepository;

  private final LoanTransactionRepository loanTransactionRepository;

  public JournalEntry find(Long id) {
    return journalEntryRepository.find(id)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.JOURNAL_ENTRY, id));
  }

  public PageResponse<JournalEntry> page(JournalEntryListQry journalEntryListQry) {
    if (journalEntryListQry.getLoanId() != null) {
      journalEntryListQry.setTransactionIds(
          loanTransactionRepository.findByLoanId(journalEntryListQry.getLoanId()).stream()
              .map(t -> t.getId().toString()).collect(Collectors.joining(",")));

      if (CharSequenceUtil.isBlank(journalEntryListQry.getTransactionIds())) {
        return PageResponse.of(journalEntryListQry.getPageSize(), journalEntryListQry.getPageIndex());
      }
    }

    return journalEntryRepository.getPage(journalEntryListQry);
  }
}
