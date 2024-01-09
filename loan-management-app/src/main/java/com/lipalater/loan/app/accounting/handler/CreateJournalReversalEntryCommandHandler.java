package com.lipalater.loan.app.accounting.handler;

import com.lipalater.loan.app.accounting.command.CreateJournalReversalEntryCommand;
import com.lipalater.loan.app.accounting.executor.JournalCommonExecutor;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.dto.accounting.journal.JournalResultDTO;
import com.lipalater.loan.dto.accounting.journal.PostJournalEntryReversalRequest;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.JOURNAL_ENTRY, action = ActionName.REVERSE)
public class CreateJournalReversalEntryCommandHandler implements
    CommandSourceHandler<CreateJournalReversalEntryCommand, JournalResultDTO> {

  private final JournalEntryRepository journalEntryRepository;

  private final JournalCommonExecutor journalCommonExecutor;

  @Override
  @Transactional(rollbackFor = Exception.class)
  public SingleResponse<JournalResultDTO> processCommand(
      CreateJournalReversalEntryCommand command) {
    PostJournalEntryReversalRequest postJournalEntryReversalRequest = command.getPostJournalEntryReversalRequest();
    List<JournalEntry> journalEntries = journalEntryRepository.findByTransactionIdAndReversedAndManualEntry(
        postJournalEntryReversalRequest.getTransactionId(), Boolean.FALSE, Boolean.TRUE);
    Assert.isTrue(journalEntries.size() > 1,
        "Journal Entries with transaction Identifier "
            + postJournalEntryReversalRequest.getTransactionId()
            + " does not exist or are not system generated/reversible");

    String reversalTransactionId = journalCommonExecutor.saveReversal(journalEntries,
        postJournalEntryReversalRequest.getComments());

    return SingleResponse.of(
        JournalResultDTO.builder()
            .officeId(journalEntries.getFirst().getOffice().getId())
            .transactionId(reversalTransactionId)
            .build());
  }
}
