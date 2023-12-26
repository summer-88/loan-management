package com.lipalater.loan.app.accounting.executor;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.google.common.collect.Lists;
import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.app.authentication.CustomUser;
import com.lipalater.loan.app.authentication.SecurityUtils;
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
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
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
    SynchronousCommandExecutor<JournalEntrySaveCommand, Result> {

  private final JournalEntryRepository journalEntryRepository;

  private final JournalEntryMapper journalEntryMapper;

  private final OfficeRepository officeRepository;

  private final GLClosureRepository glClosureRepository;

  private final PaymentDetailRepository paymentDetailRepository;

  private final PaymentTypeRepository paymentTypeRepository;

  private final CurrencyRepository currencyRepository;

  private final GLAccountRepository glAccountRepository;

  private final AccountingRuleRepository accountingRuleRepository;

  @Override
  @Transactional(rollbackFor = Exception.class)
  public SingleResponse<Result> handler(JournalEntrySaveCommand cmd) {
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

    BigDecimal totalDebit = cmd.getDebits().stream().map(e -> e.getAmount())
        .reduce(BigDecimal.ZERO, BigDecimal::add);
    BigDecimal totalCredit = cmd.getCredits().stream().map(e -> e.getAmount())
        .reduce(BigDecimal.ZERO, BigDecimal::add);
    Assert.isTrue(totalDebit.compareTo(totalCredit) == 0,
        "Sum of All Debits must equal the sum of all Credits for a Journal Entry");

    PaymentDetail paymentDetail = null;
    if (cmd.getPaymentTypeId() != null) {
      PaymentType paymentType = paymentTypeRepository.find(cmd.getPaymentTypeId())
          .orElseThrow(() -> ExceptionFactory.notFound("PaymentType", cmd.getPaymentTypeId()));

      paymentDetail = new PaymentDetail();
      paymentDetail.setPaymentType(paymentType);
      paymentDetail.setAccountNumber(cmd.getAccountNumber());
      paymentDetail.setBankNumber(cmd.getBankNumber());
      paymentDetail.setCheckNumber(cmd.getCheckNumber());
      paymentDetail.setReceiptNumber(cmd.getReceiptNumber());
      paymentDetail.setRoutingCode(cmd.getRoutingCode());

      paymentDetail = paymentDetailRepository.save(paymentDetail);
    }

    cmd.setTransactionId(generateTransactionId(cmd.getOfficeId()));

    if (cmd.getAccountingRuleId() != null) {
      AccountingRule accountingRule = accountingRuleRepository.find(cmd.getAccountingRuleId())
          .orElseThrow(() -> ExceptionFactory
              .notFound("AccountingRule", cmd.getAccountingRuleId()));

      if (accountingRule.getAccountToCredit() == null
          || accountingRule.getAccountToDebit() == null) {
        Map<JournalType, List<AccountingRuleTag>> ruleTagMap = accountingRule.getAccountingRuleTags()
            .stream().collect(
                Collectors.groupingBy(AccountingRuleTag::getJournalType));

        if (accountingRule.getAccountToCredit() == null) {
          List<Long> creditTagIds = ruleTagMap.get(JournalType.CREDIT).stream()
              .map(AccountingRuleTag::getTagId).distinct()
              .toList();
          List<GLAccount> creditGLAccountList = glAccountRepository.findByTagIdIn(creditTagIds);
          cmd.getCredits().forEach(c ->
              Assert.isTrue(
                  creditGLAccountList.stream().anyMatch(g -> g.getId().equals(c.getGlAccountId())),
                  "Invalid Credits")
          );
        }

        if (accountingRule.getAccountToDebit() == null) {
          List<Long> debitTagIds = ruleTagMap.get(JournalType.DEBIT).stream()
              .map(AccountingRuleTag::getTagId).distinct()
              .toList();
          List<GLAccount> debitGLAccountList = glAccountRepository.findByTagIdIn(debitTagIds);
          cmd.getDebits().forEach(c ->
              Assert.isTrue(
                  debitGLAccountList.stream().anyMatch(g -> g.getId().equals(c.getGlAccountId())),
                  "Invalid Debits")
          );
        }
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
        Result.builder()
            .resourceId(paymentDetail.getId())
            .build());
  }

  private void checkGLAccount(GLAccount glAccount,
      List<SingleDebitOrCreditEntrySaveCommand> singleDebitOrCreditEntrySaveCommandList) {
    Assert.isTrue(singleDebitOrCreditEntrySaveCommandList.size() == 1,
        "Debit or credit accounts size should be one");
    Assert.isTrue(
        glAccount.getId().equals(singleDebitOrCreditEntrySaveCommandList.get(0).getGlAccountId()),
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
          .orElseThrow(() -> ExceptionFactory.notFound("GL Account", c.getGlAccountId()));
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

  private String generateTransactionId(final Long officeId) {
    final CustomUser user = SecurityUtils.getCurrentUser();
    final Long time = System.currentTimeMillis();
    final String uniqueVal = String.valueOf(time) + user.getId() + officeId;
    return Long.toHexString(Long.parseLong(uniqueVal));
  }

  @Override
  public ActionName getActionName() {
    return ActionName.CREATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.JOURNALENTRY;
  }
}
