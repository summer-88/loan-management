package com.lipalater.loan.app.accounting.handler;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.lipalater.loan.app.accounting.command.CreateJournalBalanceEntryCommand;
import com.lipalater.loan.app.accounting.executor.JournalCommonExecutor;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.model.FinancialActivityAccount;
import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.accounting.repository.FinancialActivityAccountRepository;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import com.lipalater.loan.dto.accounting.journal.JournalResultDTO;
import com.lipalater.loan.dto.accounting.journal.PostJournalEntryRequest;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.DEFINE_OPENING_BALANCE, action = ActionName.CREATE)
public class CreateJournalBalanceEntryCommandHandler implements
    CommandSourceHandler<CreateJournalBalanceEntryCommand, JournalResultDTO> {

  private final JournalEntryRepository journalEntryRepository;

  private final JournalCommonExecutor journalCommonExecutor;

  private final FinancialActivityAccountRepository financialActivityAccountRepository;

  @Override
  @Transactional(rollbackFor = Exception.class)
  public SingleResponse<JournalResultDTO> processCommand(CreateJournalBalanceEntryCommand command) {
    PostJournalEntryRequest postJournalEntryRequest = command.getPostJournalEntryRequest();
    Office office = journalCommonExecutor.checkJournal(postJournalEntryRequest);

    FinancialActivityAccount financialActivityAccount = financialActivityAccountRepository.findFirstByFinancialActivityType(
        FinancialActivityType.OPENING_BALANCES_TRANSFER_CONTRA);
    Assert.isTrue(financialActivityAccount != null,
        "Financial Activity account with for the financial Activity with opening balance transfer contra not found");
    Assert.isFalse(
        journalEntryRepository.existsByGlAccountNot(financialActivityAccount.getGlAccount()),
        "Defining Opening balances is not allowed after journal entries posted");
    Assert.isTrue(financialActivityAccount.getGlAccount().getType().equals(GLAccountType.EQUITY),
        "Global configuration 'office-opening-balances-contra-account' value is not an equity type account");

    // 已存在的，生成reversal
    List<JournalEntry> existJournalEntries = journalEntryRepository.findByOfficeAndGlAccountAndReversed(
        office, financialActivityAccount.getGlAccount(), Boolean.FALSE);
    if (CollUtil.isNotEmpty(existJournalEntries)) {
      journalCommonExecutor.saveReversal(existJournalEntries,
          postJournalEntryRequest.getComments());
    }

    String transactionId = journalCommonExecutor.generateTransactionId(
        postJournalEntryRequest.getOfficeId());
    postJournalEntryRequest.setTransactionId(transactionId);

    // 先根据command生成journal entry，再根据financial activity 对应的gl account生成journal entry(type也要反过来)
    List<JournalEntry> journalEntryList = journalCommonExecutor.saveJournalEntry(
        postJournalEntryRequest, office, null);
    List<JournalEntry> financialActivityJournalEntryList = new ArrayList<>();
    journalEntryList.forEach(j -> {
      JournalEntry financialActivityJournalEntry = new JournalEntry();
      BeanUtil.copyProperties(j, financialActivityJournalEntry, "id");
      financialActivityJournalEntry.setGlAccount(financialActivityAccount.getGlAccount());
      financialActivityJournalEntry.setJournalEntryType(
          j.getJournalEntryType().equals(JournalEntryType.DEBIT) ? JournalEntryType.CREDIT
              : JournalEntryType.DEBIT);
      financialActivityJournalEntryList.add(financialActivityJournalEntry);
    });
    journalEntryRepository.saveAll(financialActivityJournalEntryList);

    return SingleResponse.of(
        JournalResultDTO.builder()
            .officeId(office.getId())
            .transactionId(transactionId)
            .build());
  }
}
