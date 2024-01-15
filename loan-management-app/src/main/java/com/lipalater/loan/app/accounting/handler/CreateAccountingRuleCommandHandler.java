package com.lipalater.loan.app.accounting.handler;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.app.accounting.command.CreateAccountingRuleCommand;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.model.AccountingRule;
import com.lipalater.loan.domain.accounting.model.AccountingRuleTag;
import com.lipalater.loan.domain.accounting.repository.AccountingRuleRepository;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import com.lipalater.loan.dto.accounting.rule.PostAccountingRuleRequest;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.AccountingRuleMapper;
import java.util.Arrays;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.ACCOUNTING_RULE, action = ActionName.CREATE)
public class CreateAccountingRuleCommandHandler implements
    CommandSourceHandler<CreateAccountingRuleCommand, Result> {

  private final AccountingRuleRepository accountingRuleRepository;

  private final AccountingRuleMapper accountingRuleMapper;

  private final OfficeRepository officeRepository;

  private final GLAccountRepository glAccountRepository;

  @Override
  public SingleResponse<Result> processCommand(CreateAccountingRuleCommand command) {
    PostAccountingRuleRequest postAccountingRuleRequest = command.getPostAccountingRuleRequest();

    Assert.isFalse(
        postAccountingRuleRequest.getAccountToCredit() == null && CharSequenceUtil.isBlank(
            postAccountingRuleRequest.getCreditTags()),
        "accountToCredit or creditTags required");
    Assert.isFalse(
        postAccountingRuleRequest.getAccountToDebit() == null && CharSequenceUtil.isBlank(
            postAccountingRuleRequest.getDebitTags()),
        "accountToDebit or debitTags required");

    Assert.isFalse(
        postAccountingRuleRequest.getAccountToCredit() != null && CharSequenceUtil.isNotBlank(
            postAccountingRuleRequest.getCreditTags()),
        "Either accountToCredit or creditTags should be null");
    Assert.isFalse(
        postAccountingRuleRequest.getAccountToDebit() != null && CharSequenceUtil.isNotBlank(
            postAccountingRuleRequest.getDebitTags()),
        "Either accountToDebit or debitTags should be null");

    AccountingRule accountingRule = accountingRuleRepository.findByNameIgnoreCase(
        postAccountingRuleRequest.getName());
    Assert.isTrue(accountingRule == null, "Accounting rule already exists");

    if (postAccountingRuleRequest.getOfficeId() != null) {
      Assert.isTrue(
          officeRepository.find(postAccountingRuleRequest.getOfficeId()).orElse(null) != null,
          "office not exist");
    }

    if (postAccountingRuleRequest.getAccountToDebit() != null) {
      Assert.isTrue(
          glAccountRepository.find(postAccountingRuleRequest.getAccountToDebit()).orElse(null)
              != null,
          "accountToDebit not exist");
    }

    if (postAccountingRuleRequest.getAccountToCredit() != null) {
      Assert.isTrue(
          glAccountRepository.find(postAccountingRuleRequest.getAccountToCredit()).orElse(null)
              != null,
          "accountToCredit not exist");
    }

    AccountingRule domain = accountingRuleMapper.postRequestToDomain(postAccountingRuleRequest);
    if (CharSequenceUtil.isNotBlank(postAccountingRuleRequest.getCreditTags())) {
      domain.getAccountingRuleTags().addAll(
          Arrays.stream(postAccountingRuleRequest.getCreditTags().split(","))
              .map(t -> {
                AccountingRuleTag accountingRuleTag = new AccountingRuleTag();
                accountingRuleTag.setTagId(Long.parseLong(t));
                accountingRuleTag.setJournalEntryType(JournalEntryType.CREDIT);
                return accountingRuleTag;
              }).toList());
    }

    if (CharSequenceUtil.isNotBlank(postAccountingRuleRequest.getDebitTags())) {
      domain.getAccountingRuleTags().addAll(
          Arrays.stream(postAccountingRuleRequest.getDebitTags().split(","))
              .map(t -> {
                AccountingRuleTag accountingRuleTag = new AccountingRuleTag();
                accountingRuleTag.setTagId(Long.parseLong(t));
                accountingRuleTag.setJournalEntryType(JournalEntryType.DEBIT);
                return accountingRuleTag;
              }).toList());
    }

    return SingleResponse.of(
        Result.builder()
            .resourceId(accountingRuleRepository.save(domain).getId())
            .build());
  }
}
