package com.lipalater.loan.app.accounting.service;

import com.lipalater.loan.api.accounting.AccountingRuleService;
import com.lipalater.loan.app.accounting.executor.AccountingRuleDeleteCmdExe;
import com.lipalater.loan.app.accounting.executor.AccountingRuleSaveCmdExe;
import com.lipalater.loan.app.accounting.executor.query.AccountingRuleQueryExecutor;
import com.lipalater.loan.domain.accounting.model.AccountingRule;
import com.lipalater.loan.dto.accounting.rule.AccountingRuleDTO;
import com.lipalater.loan.dto.accounting.rule.AccountingRuleSaveCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.CommonDeleteCommand;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.AccountingRuleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountingRuleServiceImpl implements AccountingRuleService {

  private final AccountingRuleSaveCmdExe accountingRuleSaveCmdExe;

  private final AccountingRuleMapper accountingRuleMapper;

  private final AccountingRuleQueryExecutor accountingRuleQueryExecutor;

  private final AccountingRuleDeleteCmdExe accountingRuleDeleteCmdExe;

  @Override
  public SingleResponse<Result> saveAccountingRule(
      AccountingRuleSaveCommand accountingRuleSaveCommand) {
    return accountingRuleSaveCmdExe.execute(accountingRuleSaveCommand);
  }

  @Override
  public SingleResponse<AccountingRuleDTO> retrieveAccountingRule(Long id) {
    return SingleResponse.of(accountingRuleMapper.toDTO(accountingRuleQueryExecutor.find(id)));
  }

  @Override
  public PageResponse<AccountingRuleDTO> retrieveAllAccountingRules(PageQuery pageQuery) {
    PageResponse<AccountingRule> pageResponse = accountingRuleQueryExecutor.page(pageQuery);

    return PageResponse.of(accountingRuleMapper.toDTOList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }

  @Override
  public SingleResponse<Result> delete(Long id) {
    return accountingRuleDeleteCmdExe.execute(CommonDeleteCommand.builder().id(id).build());
  }
}
