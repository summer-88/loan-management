package com.lipalater.loan.app.accounting.executor;

import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.accounting.model.AccountingRule;
import com.lipalater.loan.domain.accounting.model.AccountingRuleTag;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.model.PaymentDetail;
import com.lipalater.loan.domain.accounting.repository.AccountingRuleRepository;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.accounting.repository.PaymentDetailRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.organisation.repository.PaymentTypeRepository;
import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import com.lipalater.loan.dto.accounting.journal.JournalEntrySaveCommand;
import com.lipalater.loan.dto.accounting.journal.JournalResultDTO;
import com.lipalater.loan.dto.accounting.journal.SingleDebitOrCreditEntrySaveCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class JournalEntrySaveCmdExe extends
    SynchronousCommandExecutor<JournalEntrySaveCommand, JournalResultDTO> {

  private final PaymentDetailRepository paymentDetailRepository;

  private final PaymentTypeRepository paymentTypeRepository;

  private final GLAccountRepository glAccountRepository;

  private final AccountingRuleRepository accountingRuleRepository;

  private final JournalCommonExecutor journalCommonExecutor;

  @Override
  @Transactional(rollbackFor = Exception.class)
  public SingleResponse<JournalResultDTO> handler(JournalEntrySaveCommand cmd) {
    Office office = journalCommonExecutor.checkJournal(cmd);

    PaymentDetail paymentDetail = savePaymentDetail(cmd);

    cmd.setTransactionId(journalCommonExecutor.generateTransactionId(cmd.getOfficeId()));

    if (cmd.getAccountingRuleId() != null) {
      AccountingRule accountingRule = accountingRuleRepository.find(cmd.getAccountingRuleId())
          .orElseThrow(() -> ExceptionFactory
              .notFound(EntityName.ACCOUNTING_RULE, cmd.getAccountingRuleId()));

      if (accountingRule.getAccountToCredit() == null
          || accountingRule.getAccountToDebit() == null) {
        Map<JournalEntryType, List<AccountingRuleTag>> ruleTagMap = accountingRule.getAccountingRuleTags()
            .stream().collect(
                Collectors.groupingBy(AccountingRuleTag::getJournalEntryType));

        checkCreditOrDebit(accountingRule.getAccountToCredit(),
            ruleTagMap.get(JournalEntryType.CREDIT),
            cmd.getCredits(), JournalEntryType.CREDIT);
        checkCreditOrDebit(accountingRule.getAccountToDebit(),
            ruleTagMap.get(JournalEntryType.DEBIT),
            cmd.getDebits(), JournalEntryType.DEBIT);
      }

      if (accountingRule.getAccountToCredit() != null
          || accountingRule.getAccountToDebit() != null) {
        if (accountingRule.getAccountToCredit() != null) {
          checkGLAccount(accountingRule.getAccountToCredit(), cmd.getCredits());
        }

        if (accountingRule.getAccountToDebit() != null) {
          checkGLAccount(accountingRule.getAccountToDebit(), cmd.getDebits());
        }
      }
    }

    journalCommonExecutor.saveJournalEntry(cmd, office, paymentDetail);

    return SingleResponse.of(
        JournalResultDTO.builder()
            .officeId(office.getId())
            .transactionId(cmd.getTransactionId())
            .build());
  }

  private void checkCreditOrDebit(GLAccount glAccount, List<AccountingRuleTag> tagList,
      List<SingleDebitOrCreditEntrySaveCommand> entryList, JournalEntryType journalEntryType) {
    if (glAccount == null) {
      List<Long> tagIds = tagList.stream()
          .map(AccountingRuleTag::getTagId).distinct()
          .toList();
      List<GLAccount> gLAccountList = glAccountRepository.findByTagIdIn(tagIds);
      entryList.forEach(c ->
          Assert.isTrue(
              gLAccountList.stream().anyMatch(g -> g.getId().equals(c.getGlAccountId())),
              "Invalid " + journalEntryType.name())
      );
    }
  }

  private PaymentDetail savePaymentDetail(JournalEntrySaveCommand cmd) {
    PaymentDetail paymentDetail = null;
    if (cmd.getPaymentTypeId() != null) {
      PaymentType paymentType = paymentTypeRepository.find(cmd.getPaymentTypeId())
          .orElseThrow(
              () -> ExceptionFactory.notFound(EntityName.PAYMENT_TYPE, cmd.getPaymentTypeId()));

      paymentDetail = new PaymentDetail();
      paymentDetail.setPaymentType(paymentType);
      paymentDetail.setAccountNumber(cmd.getAccountNumber());
      paymentDetail.setBankNumber(cmd.getBankNumber());
      paymentDetail.setCheckNumber(cmd.getCheckNumber());
      paymentDetail.setReceiptNumber(cmd.getReceiptNumber());
      paymentDetail.setRoutingCode(cmd.getRoutingCode());

      paymentDetail = paymentDetailRepository.save(paymentDetail);
    }

    return paymentDetail;
  }

  private void checkGLAccount(GLAccount glAccount,
      List<SingleDebitOrCreditEntrySaveCommand> singleDebitOrCreditEntrySaveCommandList) {
    Assert.isTrue(singleDebitOrCreditEntrySaveCommandList.size() == 1,
        "Debit or credit accounts size should be one");
    Assert.isTrue(
        glAccount.getId()
            .equals(singleDebitOrCreditEntrySaveCommandList.getFirst().getGlAccountId()),
        "Invalid debit or credit accounts are passed");
  }

  @Override
  public ActionName getActionName() {
    return ActionName.CREATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.JOURNAL_ENTRY;
  }
}
