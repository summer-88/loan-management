package com.lipalater.loan.app.accounting.executor;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.google.common.collect.Lists;
import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.accounting.model.AccountingRule;
import com.lipalater.loan.domain.accounting.model.AccountingRuleTag;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.accounting.model.PaymentDetail;
import com.lipalater.loan.domain.accounting.repository.AccountingRuleRepository;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.accounting.repository.GLClosureRepository;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.accounting.repository.PaymentDetailRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.domain.organisation.repository.PaymentTypeRepository;
import com.lipalater.loan.dto.accounting.enums.JournalType;
import com.lipalater.loan.dto.accounting.journal.JournalEntrySaveCommand;
import com.lipalater.loan.dto.accounting.journal.SingleDebitOrCreditEntrySaveCommand;
import com.lipalater.loan.dto.accounting.pojo.JournalResult;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.JournalEntryMapper;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class JournalEntrySaveCmdExe extends
    SynchronousCommandExecutor<JournalEntrySaveCommand, JournalResult> {

  private final JournalEntryRepository journalEntryRepository;

  private final JournalEntryMapper journalEntryMapper;

  private final OfficeRepository officeRepository;

  private final GLClosureRepository glClosureRepository;

  private final PaymentDetailRepository paymentDetailRepository;

  private final PaymentTypeRepository paymentTypeRepository;

  private final CurrencyRepository currencyRepository;

  private final GLAccountRepository glAccountRepository;

  private final AccountingRuleRepository accountingRuleRepository;

  private final JournalCommonExecutor journalCommonExecutor;

  @Override
  @Transactional(rollbackFor = Exception.class)
  public SingleResponse<JournalResult> handler(JournalEntrySaveCommand cmd) {
    Office office = officeRepository.find(cmd.getOfficeId()).orElse(null);
    Assert.isTrue(office != null, "office does not exist");

    Assert.isTrue(CollUtil.isNotEmpty(cmd.getCredits()) && CollUtil.isNotEmpty(cmd.getDebits()),
        "Journal Entry must have at least one Debit and one Credit");

    Currency currency = currencyRepository.findAll().stream()
        .filter(c -> c.getCode().equals(cmd.getCurrencyCode()))
        .findAny().orElse(null);
    Assert.isTrue(currency != null, "currency does not exist");

    LocalDate today = LocalDate.now();
    Assert.isFalse(LocalDateTimeUtil.parseDate(cmd.getTransactionDate()).isAfter(today),
        "The journal entry cannot be made for a future date");

    GLClosure glClosure = glClosureRepository.findFirstByOfficeIdOrderByClosingDateDesc(
        cmd.getOfficeId());
    if (glClosure != null) {
      Assert.isTrue(
          LocalDateTimeUtil.parseDate(cmd.getTransactionDate()).isAfter(glClosure.getClosingDate()),
          "Journal entry cannot be made prior to last account closing date for the branch");
    }

    BigDecimal totalDebit = cmd.getDebits().stream()
        .map(SingleDebitOrCreditEntrySaveCommand::getAmount)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
    BigDecimal totalCredit = cmd.getCredits().stream()
        .map(SingleDebitOrCreditEntrySaveCommand::getAmount)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
    Assert.isTrue(totalDebit.compareTo(totalCredit) == 0,
        "Sum of All Debits must equal the sum of all Credits for a Journal Entry");

    PaymentDetail paymentDetail = savePaymentDetail(cmd);

    cmd.setTransactionId(journalCommonExecutor.generateTransactionId(cmd.getOfficeId()));

    if (cmd.getAccountingRuleId() != null) {
      AccountingRule accountingRule = accountingRuleRepository.find(cmd.getAccountingRuleId())
          .orElseThrow(() -> ExceptionFactory
              .notFound(EntityName.ACCOUNTING_RULE, cmd.getAccountingRuleId()));

      if (accountingRule.getAccountToCredit() == null
          || accountingRule.getAccountToDebit() == null) {
        Map<JournalType, List<AccountingRuleTag>> ruleTagMap = accountingRule.getAccountingRuleTags()
            .stream().collect(
                Collectors.groupingBy(AccountingRuleTag::getJournalType));

        checkCreditOrDebit(accountingRule.getAccountToCredit(), ruleTagMap.get(JournalType.CREDIT),
            cmd.getCredits(), JournalType.CREDIT);
        checkCreditOrDebit(accountingRule.getAccountToDebit(), ruleTagMap.get(JournalType.DEBIT),
            cmd.getDebits(), JournalType.DEBIT);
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

    saveJournalEntry(cmd, office, paymentDetail);

    return SingleResponse.of(
        JournalResult.builder()
            .officeId(cmd.getOfficeId())
            .transactionId(cmd.getTransactionId())
            .build());
  }

  private void checkCreditOrDebit(GLAccount glAccount, List<AccountingRuleTag> tagList,
      List<SingleDebitOrCreditEntrySaveCommand> entryList, JournalType journalType) {
    if (glAccount == null) {
      List<Long> tagIds = tagList.stream()
          .map(AccountingRuleTag::getTagId).distinct()
          .toList();
      List<GLAccount> gLAccountList = glAccountRepository.findByTagIdIn(tagIds);
      entryList.forEach(c ->
          Assert.isTrue(
              gLAccountList.stream().anyMatch(g -> g.getId().equals(c.getGlAccountId())),
              "Invalid " + journalType.name())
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

  private void saveJournalEntry(JournalEntrySaveCommand cmd, Office office,
      PaymentDetail paymentDetail) {
    List<SingleDebitOrCreditEntrySaveCommand> singleDebitOrCreditEntrySaveCommandList = Lists.newArrayList();
    singleDebitOrCreditEntrySaveCommandList.addAll(cmd.getCredits().stream().map(c -> {
      c.setJournalType(JournalType.CREDIT);
      return c;
    }).toList());
    singleDebitOrCreditEntrySaveCommandList.addAll(cmd.getDebits().stream().map(c -> {
      c.setJournalType(JournalType.DEBIT);
      return c;
    }).toList());
    List<JournalEntry> journalEntries = Lists.newArrayList();
    singleDebitOrCreditEntrySaveCommandList.forEach(c -> {
      GLAccount glAccount = glAccountRepository.find(c.getGlAccountId())
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.GL_ACCOUNT, c.getGlAccountId()));
      Assert.isFalse(glAccount.getDisabled(), "Target account has been disabled");
      Assert.isTrue(glAccount.getManualEntriesAllowed(),
          "Target account does not allow manual adjustments");

      JournalEntry journalEntry = journalEntryMapper.cmdToDomain(cmd);
      journalEntry.setOffice(office);
      journalEntry.setPaymentDetail(paymentDetail);
      journalEntry.setGlAccount(glAccount);
      journalEntry.setJournalEntryType(c.getJournalType());
      journalEntry.setAmount(c.getAmount());
      journalEntry.setComments(Optional.ofNullable(c.getComments()).orElse(cmd.getComments()));
      journalEntries.add(journalEntry);
    });
    journalEntryRepository.saveAll(journalEntries);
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
