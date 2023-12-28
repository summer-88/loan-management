package com.lipalater.loan.app.accounting.executor;

import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.accounting.repository.GLClosureRepository;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.dto.accounting.journal.JournalEntryReversalCommand;
import com.lipalater.loan.dto.accounting.pojo.JournalResult;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class JournalEntryReversalCmdExe extends
    SynchronousCommandExecutor<JournalEntryReversalCommand, JournalResult> {

  private final JournalEntryRepository journalEntryRepository;

  private final GLClosureRepository glClosureRepository;

  private final JournalCommonExecutor journalCommonExecutor;

  @Override
  @Transactional(rollbackFor = Exception.class)
  public SingleResponse<JournalResult> handler(JournalEntryReversalCommand cmd) {
    List<JournalEntry> journalEntries = journalEntryRepository.findByTransactionIdAndReversedAndManualEntry(
        cmd.getTransactionId(), Boolean.FALSE, Boolean.TRUE);
    Assert.isTrue(journalEntries.size() > 1,
        "Journal Entries with transaction Identifier " + cmd.getTransactionId()
            + " does not exist or are not system generated/reversible");

    String reversalTransactionId = journalCommonExecutor.saveReversal(journalEntries,
        cmd.getComments());

    return SingleResponse.of(
        JournalResult.builder()
            .officeId(journalEntries.getFirst().getOffice().getId())
            .transactionId(reversalTransactionId)
            .build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.REVERSE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.JOURNAL_ENTRY;
  }
}
