package com.lipalater.loan.app.accounting.executor;

import cn.hutool.core.bean.BeanUtil;
import com.google.common.collect.Lists;
import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.accounting.repository.GLClosureRepository;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.dto.accounting.journal.JournalEntryReversalCommand;
import com.lipalater.loan.dto.accounting.pojo.JournalResult;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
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

    Long officeId = journalEntries.getFirst().getOffice().getId();
    LocalDate transactionDate = journalEntries.getFirst().getTransactionDate();
    GLClosure glClosure = glClosureRepository.findFirstByOfficeIdOrderByClosingDateDesc(officeId);
    if (glClosure != null) {
      Assert.isTrue(
          transactionDate.isAfter(glClosure.getClosingDate()),
          "Journal entry cannot be made prior to last account closing date for the branch");
    }

    String reversalTransactionId = journalCommonExecutor.generateTransactionId(officeId);
    List<JournalEntry> reversalEntries = Lists.newLinkedList();
    journalEntries.forEach(j -> {
      JournalEntry reversal = new JournalEntry();
      BeanUtil.copyProperties(j, reversal, "id");
      reversal.setTransactionId(reversalTransactionId);
      reversal.setManualEntry(true);
      reversal.setComments(Optional.ofNullable(cmd.getComments()).orElse(
          "Reversal entry for Journal Entry with Entry Id  :" + j.getId() + " and transaction Id "
              + j.getTransactionId()));
      reversalEntries.add(reversal);

      j.setReversed(true);
      j.setReversalJournalEntry(reversal);
    });
    journalEntryRepository.saveAll(reversalEntries);
    journalEntryRepository.saveAll(journalEntries);

    return SingleResponse.of(
        JournalResult.builder()
            .officeId(officeId)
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
