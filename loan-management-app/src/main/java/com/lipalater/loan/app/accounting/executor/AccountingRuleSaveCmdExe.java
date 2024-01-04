package com.lipalater.loan.app.accounting.executor;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.accounting.model.AccountingRule;
import com.lipalater.loan.domain.accounting.model.AccountingRuleTag;
import com.lipalater.loan.domain.accounting.repository.AccountingRuleRepository;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import com.lipalater.loan.dto.accounting.rule.AccountingRuleSaveCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.AccountingRuleMapper;
import java.util.Arrays;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AccountingRuleSaveCmdExe extends
    SynchronousCommandExecutor<AccountingRuleSaveCommand, Result> {

  private final AccountingRuleRepository accountingRuleRepository;

  private final AccountingRuleMapper accountingRuleMapper;

  private final OfficeRepository officeRepository;

  private final GLAccountRepository glAccountRepository;

  @Override
  public SingleResponse<Result> handler(AccountingRuleSaveCommand cmd) {
    Assert.isFalse(
        cmd.getAccountToCredit() == null && CharSequenceUtil.isBlank(cmd.getCreditTags()),
        "accountToCredit or creditTags required");
    Assert.isFalse(cmd.getAccountToDebit() == null && CharSequenceUtil.isBlank(cmd.getDebitTags()),
        "accountToDebit or debitTags required");

    Assert.isFalse(
        cmd.getAccountToCredit() != null && CharSequenceUtil.isNotBlank(cmd.getCreditTags()),
        "Either accountToCredit or creditTags should be null");
    Assert.isFalse(
        cmd.getAccountToDebit() != null && CharSequenceUtil.isNotBlank(cmd.getDebitTags()),
        "Either accountToDebit or debitTags should be null");

    AccountingRule accountingRule = accountingRuleRepository.findByNameIgnoreCase(cmd.getName());

    if (cmd.getId() == null) {
      Assert.isTrue(accountingRule == null, "Accounting rule already exists");
    } else {
      AccountingRule exist = accountingRuleRepository.find(cmd.getId())
          .orElseThrow(() -> new NotFoundException("id not found"));
      Assert.isTrue(accountingRule == null || accountingRule.getId().equals(exist.getId()),
          "Accounting rule already exists");
    }

    if (cmd.getOfficeId() != null) {
      Assert.isTrue(officeRepository.find(cmd.getOfficeId()).orElse(null) != null,
          "office not exist");
    }

    if (cmd.getAccountToDebit() != null) {
      Assert.isTrue(glAccountRepository.find(cmd.getAccountToDebit()).orElse(null) != null,
          "accountToDebit not exist");
    }

    if (cmd.getAccountToCredit() != null) {
      Assert.isTrue(glAccountRepository.find(cmd.getAccountToCredit()).orElse(null) != null,
          "accountToCredit not exist");
    }

    AccountingRule domain = accountingRuleMapper.cmdToDomain(cmd);
    if (CharSequenceUtil.isNotBlank(cmd.getCreditTags())) {
      domain.getAccountingRuleTags().addAll(
          Arrays.stream(cmd.getCreditTags().split(","))
              .map(t -> AccountingRuleTag.builder().tagId(Long.parseLong(t)).journalEntryType(
                  JournalEntryType.CREDIT).build()).toList());
    }

    if (CharSequenceUtil.isNotBlank(cmd.getDebitTags())) {
      domain.getAccountingRuleTags().addAll(
          Arrays.stream(cmd.getDebitTags().split(","))
              .map(t -> AccountingRuleTag.builder().tagId(Long.parseLong(t)).journalEntryType(
                  JournalEntryType.DEBIT).build()).toList());
    }

    return SingleResponse.of(
        Result.builder()
            .resourceId(accountingRuleRepository.save(domain).getId())
            .build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.CREATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.ACCOUNTING_RULE;
  }
}
