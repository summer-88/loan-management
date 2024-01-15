package com.lipalater.loan.app.accounting.handler;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.app.accounting.command.UpdateAccountingRuleCommand;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.model.AccountingRule;
import com.lipalater.loan.domain.accounting.model.AccountingRuleTag;
import com.lipalater.loan.domain.accounting.repository.AccountingRuleRepository;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import com.lipalater.loan.dto.accounting.rule.PutAccountingRuleRequest;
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
@CommandType(entity = EntityName.ACCOUNTING_RULE, action = ActionName.UPDATE)
public class UpdateAccountingRuleCommandHandler implements
    CommandSourceHandler<UpdateAccountingRuleCommand, Result> {

  private final AccountingRuleRepository accountingRuleRepository;

  private final AccountingRuleMapper accountingRuleMapper;

  private final OfficeRepository officeRepository;

  private final GLAccountRepository glAccountRepository;

  @Override
  public SingleResponse<Result> processCommand(UpdateAccountingRuleCommand command) {
    PutAccountingRuleRequest putAccountingRuleRequest = command.getPutAccountingRuleRequest();

    Assert.isFalse(
        putAccountingRuleRequest.getAccountToCredit() == null && CharSequenceUtil.isBlank(
            putAccountingRuleRequest.getCreditTags()),
        "accountToCredit or creditTags required");
    Assert.isFalse(putAccountingRuleRequest.getAccountToDebit() == null && CharSequenceUtil.isBlank(
            putAccountingRuleRequest.getDebitTags()),
        "accountToDebit or debitTags required");

    Assert.isFalse(
        putAccountingRuleRequest.getAccountToCredit() != null && CharSequenceUtil.isNotBlank(
            putAccountingRuleRequest.getCreditTags()),
        "Either accountToCredit or creditTags should be null");
    Assert.isFalse(
        putAccountingRuleRequest.getAccountToDebit() != null && CharSequenceUtil.isNotBlank(
            putAccountingRuleRequest.getDebitTags()),
        "Either accountToDebit or debitTags should be null");

    AccountingRule accountingRule = accountingRuleRepository.findByNameIgnoreCase(
        putAccountingRuleRequest.getName());
    Assert.isTrue(accountingRule == null, "Accounting rule already exists");

    AccountingRule exist = accountingRuleRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.ACCOUNTING_RULE, command.getId()));
    Assert.isTrue(accountingRule == null || accountingRule.getId().equals(exist.getId()),
        "Accounting rule already exists");

    if (putAccountingRuleRequest.getOfficeId() != null) {
      Assert.isTrue(
          officeRepository.find(putAccountingRuleRequest.getOfficeId()).orElse(null) != null,
          "office not exist");
    }

    if (putAccountingRuleRequest.getAccountToDebit() != null) {
      Assert.isTrue(
          glAccountRepository.find(putAccountingRuleRequest.getAccountToDebit()).orElse(null)
              != null,
          "accountToDebit not exist");
    }

    if (putAccountingRuleRequest.getAccountToCredit() != null) {
      Assert.isTrue(
          glAccountRepository.find(putAccountingRuleRequest.getAccountToCredit()).orElse(null)
              != null,
          "accountToCredit not exist");
    }

    AccountingRule domain = accountingRuleMapper.putRequestToDomain(putAccountingRuleRequest);
    domain.setId(command.getId());
    if (CharSequenceUtil.isNotBlank(putAccountingRuleRequest.getCreditTags())) {
      domain.getAccountingRuleTags().addAll(
          Arrays.stream(putAccountingRuleRequest.getCreditTags().split(","))
              .map(t -> {
                AccountingRuleTag accountingRuleTag = new AccountingRuleTag();
                accountingRuleTag.setTagId(Long.parseLong(t));
                accountingRuleTag.setJournalEntryType(JournalEntryType.CREDIT);
                return accountingRuleTag;
              }).toList());
    }

    if (CharSequenceUtil.isNotBlank(putAccountingRuleRequest.getDebitTags())) {
      domain.getAccountingRuleTags().addAll(
          Arrays.stream(putAccountingRuleRequest.getDebitTags().split(","))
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
