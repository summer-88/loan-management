package com.lipalater.loan.app.accounting.handler;

import com.lipalater.loan.app.accounting.command.CreateJournalEntryCommand;
import com.lipalater.loan.app.accounting.executor.JournalCommonExecutor;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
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
import com.lipalater.loan.dto.accounting.journal.JournalResultDTO;
import com.lipalater.loan.dto.accounting.journal.PostJournalEntryRequest;
import com.lipalater.loan.dto.accounting.journal.PostSingleDebitOrCreditEntryRequest;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.JOURNAL_ENTRY, action = ActionName.CREATE)
public class CreateJournalEntryCommandHandler implements
    CommandSourceHandler<CreateJournalEntryCommand, JournalResultDTO> {

  private final PaymentDetailRepository paymentDetailRepository;

  private final PaymentTypeRepository paymentTypeRepository;

  private final GLAccountRepository glAccountRepository;

  private final AccountingRuleRepository accountingRuleRepository;

  private final JournalCommonExecutor journalCommonExecutor;

  @Override
  @Transactional(rollbackFor = Exception.class)
  public SingleResponse<JournalResultDTO> processCommand(CreateJournalEntryCommand cmd) {
    PostJournalEntryRequest postJournalEntryRequest = cmd.getPostJournalEntryRequest();
    Office office = journalCommonExecutor.checkJournal(postJournalEntryRequest);

    PaymentDetail paymentDetail = savePaymentDetail(postJournalEntryRequest);

    postJournalEntryRequest.setTransactionId(
        journalCommonExecutor.generateTransactionId(postJournalEntryRequest.getOfficeId()));

    if (postJournalEntryRequest.getAccountingRuleId() != null) {
      AccountingRule accountingRule = accountingRuleRepository.find(
              postJournalEntryRequest.getAccountingRuleId())
          .orElseThrow(() -> ExceptionFactory
              .notFound(EntityName.ACCOUNTING_RULE, postJournalEntryRequest.getAccountingRuleId()));

      if (accountingRule.getAccountToCredit() == null
          || accountingRule.getAccountToDebit() == null) {
        Map<JournalEntryType, List<AccountingRuleTag>> ruleTagMap = accountingRule.getAccountingRuleTags()
            .stream().collect(
                Collectors.groupingBy(AccountingRuleTag::getJournalEntryType));

        checkCreditOrDebit(accountingRule.getAccountToCredit(),
            ruleTagMap.get(JournalEntryType.CREDIT),
            postJournalEntryRequest.getCredits(), JournalEntryType.CREDIT);
        checkCreditOrDebit(accountingRule.getAccountToDebit(),
            ruleTagMap.get(JournalEntryType.DEBIT),
            postJournalEntryRequest.getDebits(), JournalEntryType.DEBIT);
      }

      if (accountingRule.getAccountToCredit() != null
          || accountingRule.getAccountToDebit() != null) {
        if (accountingRule.getAccountToCredit() != null) {
          checkGLAccount(accountingRule.getAccountToCredit(), postJournalEntryRequest.getCredits());
        }

        if (accountingRule.getAccountToDebit() != null) {
          checkGLAccount(accountingRule.getAccountToDebit(), postJournalEntryRequest.getDebits());
        }
      }
    }

    journalCommonExecutor.saveJournalEntry(postJournalEntryRequest, office, paymentDetail);

    return SingleResponse.of(
        JournalResultDTO.builder()
            .officeId(office.getId())
            .transactionId(postJournalEntryRequest.getTransactionId())
            .build());
  }

  private PaymentDetail savePaymentDetail(PostJournalEntryRequest postJournalEntryRequest) {
    PaymentDetail paymentDetail = null;
    if (postJournalEntryRequest.getPaymentTypeId() != null) {
      PaymentType paymentType = paymentTypeRepository.find(
              postJournalEntryRequest.getPaymentTypeId())
          .orElseThrow(
              () -> ExceptionFactory.notFound(EntityName.PAYMENT_TYPE,
                  postJournalEntryRequest.getPaymentTypeId()));

      paymentDetail = new PaymentDetail();
      paymentDetail.setPaymentType(paymentType);
      paymentDetail.setAccountNumber(postJournalEntryRequest.getAccountNumber());
      paymentDetail.setBankNumber(postJournalEntryRequest.getBankNumber());
      paymentDetail.setCheckNumber(postJournalEntryRequest.getCheckNumber());
      paymentDetail.setReceiptNumber(postJournalEntryRequest.getReceiptNumber());
      paymentDetail.setRoutingCode(postJournalEntryRequest.getRoutingCode());

      paymentDetail = paymentDetailRepository.save(paymentDetail);
    }

    return paymentDetail;
  }

  private void checkCreditOrDebit(GLAccount glAccount, List<AccountingRuleTag> tagList,
      List<PostSingleDebitOrCreditEntryRequest> entryList, JournalEntryType journalEntryType) {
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

  private void checkGLAccount(GLAccount glAccount,
      List<PostSingleDebitOrCreditEntryRequest> singleDebitOrCreditEntrySaveCommandList) {
    Assert.isTrue(singleDebitOrCreditEntrySaveCommandList.size() == 1,
        "Debit or credit accounts size should be one");
    Assert.isTrue(
        glAccount.getId()
            .equals(singleDebitOrCreditEntrySaveCommandList.getFirst().getGlAccountId()),
        "Invalid debit or credit accounts are passed");
  }
}
