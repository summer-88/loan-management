package com.lipalater.loan.app.accounting.executor;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.lipalater.loan.app.authentication.CustomUser;
import com.lipalater.loan.app.authentication.SecurityUtils;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.accounting.model.PaymentDetail;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.accounting.repository.GLClosureRepository;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import com.lipalater.loan.dto.accounting.journal.JournalEntrySaveCommand;
import com.lipalater.loan.dto.accounting.journal.PostJournalEntryRequest;
import com.lipalater.loan.dto.accounting.journal.PostSingleDebitOrCreditEntryRequest;
import com.lipalater.loan.dto.accounting.journal.SingleDebitOrCreditEntrySaveCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.infrastructure.accounting.mapper.JournalEntryMapper;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JournalCommonExecutor {

  private final OfficeRepository officeRepository;

  private final GLClosureRepository glClosureRepository;

  private final CurrencyRepository currencyRepository;

  private final JournalEntryRepository journalEntryRepository;

  private final GLAccountRepository glAccountRepository;

  private final JournalEntryMapper journalEntryMapper;

  public String generateTransactionId(Long officeId) {
    final CustomUser user = SecurityUtils.getCurrentUser();
    final Long time = System.currentTimeMillis();
    final String uniqueVal = String.valueOf(time) + user.getId() + officeId;
    return Long.toHexString(Long.parseLong(uniqueVal));
  }

  public Office checkJournal(JournalEntrySaveCommand cmd) {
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

    return office;
  }

  public String saveReversal(List<JournalEntry> journalEntries, String comments) {
    Long officeId = journalEntries.getFirst().getOffice().getId();
    LocalDate transactionDate = journalEntries.getFirst().getTransactionDate();
    GLClosure glClosure = glClosureRepository.findFirstByOfficeIdOrderByClosingDateDesc(officeId);
    if (glClosure != null) {
      Assert.isTrue(
          transactionDate.isAfter(glClosure.getClosingDate()),
          "Journal entry cannot be made prior to last account closing date for the branch");
    }

    String reversalTransactionId = generateTransactionId(officeId);
    journalEntries.forEach(j -> {
      JournalEntry reversal = new JournalEntry();
      BeanUtil.copyProperties(j, reversal, "id");
      reversal.setTransactionId(reversalTransactionId);
      reversal.setManualEntry(true);
      reversal.setComments(Optional.ofNullable(comments).orElse(
          "Reversal entry for Journal Entry with Entry Id  :" + j.getId() + " and transaction Id "
              + j.getTransactionId()));
      reversal = journalEntryRepository.save(reversal);

      j.setReversed(true);
      j.setReversalJournalEntry(reversal);
    });

    journalEntryRepository.saveAll(journalEntries);

    return reversalTransactionId;
  }

  public List<JournalEntry> saveJournalEntry(JournalEntrySaveCommand cmd, Office office,
      PaymentDetail paymentDetail) {
    List<SingleDebitOrCreditEntrySaveCommand> singleDebitOrCreditEntrySaveCommandList = new ArrayList<>();
    singleDebitOrCreditEntrySaveCommandList.addAll(cmd.getCredits().stream().map(c -> {
      c.setJournalEntryType(JournalEntryType.CREDIT);
      return c;
    }).toList());
    singleDebitOrCreditEntrySaveCommandList.addAll(cmd.getDebits().stream().map(c -> {
      c.setJournalEntryType(JournalEntryType.DEBIT);
      return c;
    }).toList());
    List<JournalEntry> journalEntries = new ArrayList<>();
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
      journalEntry.setJournalEntryType(c.getJournalEntryType());
      journalEntry.setAmount(c.getAmount());
      journalEntry.setComments(Optional.ofNullable(c.getComments()).orElse(cmd.getComments()));
      journalEntries.add(journalEntry);
    });
    journalEntryRepository.saveAll(journalEntries);

    return journalEntries;
  }

  public Office checkJournal(PostJournalEntryRequest postJournalEntryRequest) {
    Office office = officeRepository.find(postJournalEntryRequest.getOfficeId()).orElse(null);
    Assert.isTrue(office != null, "office does not exist");

    Assert.isTrue(CollUtil.isNotEmpty(postJournalEntryRequest.getCredits()) && CollUtil.isNotEmpty(
            postJournalEntryRequest.getDebits()),
        "Journal Entry must have at least one Debit and one Credit");

    Currency currency = currencyRepository.findAll().stream()
        .filter(c -> c.getCode().equals(postJournalEntryRequest.getCurrencyCode()))
        .findAny().orElse(null);
    Assert.isTrue(currency != null, "currency does not exist");

    LocalDate today = LocalDate.now();
    Assert.isFalse(
        LocalDateTimeUtil.parseDate(postJournalEntryRequest.getTransactionDate()).isAfter(today),
        "The journal entry cannot be made for a future date");

    GLClosure glClosure = glClosureRepository.findFirstByOfficeIdOrderByClosingDateDesc(
        postJournalEntryRequest.getOfficeId());
    if (glClosure != null) {
      Assert.isTrue(
          LocalDateTimeUtil.parseDate(postJournalEntryRequest.getTransactionDate())
              .isAfter(glClosure.getClosingDate()),
          "Journal entry cannot be made prior to last account closing date for the branch");
    }

    BigDecimal totalDebit = postJournalEntryRequest.getDebits().stream()
        .map(PostSingleDebitOrCreditEntryRequest::getAmount)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
    BigDecimal totalCredit = postJournalEntryRequest.getCredits().stream()
        .map(PostSingleDebitOrCreditEntryRequest::getAmount)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
    Assert.isTrue(totalDebit.compareTo(totalCredit) == 0,
        "Sum of All Debits must equal the sum of all Credits for a Journal Entry");

    return office;
  }

  public List<JournalEntry> saveJournalEntry(PostJournalEntryRequest postJournalEntryRequest,
      Office office,
      PaymentDetail paymentDetail) {
    List<PostSingleDebitOrCreditEntryRequest> singleDebitOrCreditEntrySaveCommandList = new ArrayList<>();
    singleDebitOrCreditEntrySaveCommandList.addAll(
        postJournalEntryRequest.getCredits().stream().map(c -> {
          c.setJournalEntryType(JournalEntryType.CREDIT);
          return c;
        }).toList());
    singleDebitOrCreditEntrySaveCommandList.addAll(
        postJournalEntryRequest.getDebits().stream().map(c -> {
          c.setJournalEntryType(JournalEntryType.DEBIT);
          return c;
        }).toList());
    List<JournalEntry> journalEntries = new ArrayList<>();
    singleDebitOrCreditEntrySaveCommandList.forEach(c -> {
      GLAccount glAccount = glAccountRepository.find(c.getGlAccountId())
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.GL_ACCOUNT, c.getGlAccountId()));
      Assert.isFalse(glAccount.getDisabled(), "Target account has been disabled");
      Assert.isTrue(glAccount.getManualEntriesAllowed(),
          "Target account does not allow manual adjustments");

      JournalEntry journalEntry = journalEntryMapper.postRequestToDomain(postJournalEntryRequest);
      journalEntry.setOffice(office);
      journalEntry.setPaymentDetail(paymentDetail);
      journalEntry.setGlAccount(glAccount);
      journalEntry.setJournalEntryType(c.getJournalEntryType());
      journalEntry.setAmount(c.getAmount());
      journalEntry.setComments(
          Optional.ofNullable(c.getComments()).orElse(postJournalEntryRequest.getComments()));
      journalEntries.add(journalEntry);
    });
    journalEntryRepository.saveAll(journalEntries);

    return journalEntries;
  }
}
