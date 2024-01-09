package com.lipalater.loan.app.accounting.service;

import com.lipalater.loan.api.accounting.AccountingRuleService;
import com.lipalater.loan.app.accounting.command.CreateAccountingRuleCommand;
import com.lipalater.loan.app.accounting.command.DeleteAccountingRuleCommand;
import com.lipalater.loan.app.accounting.command.UpdateAccountingRuleCommand;
import com.lipalater.loan.app.accounting.executor.AccountingRuleDeleteCmdExe;
import com.lipalater.loan.app.accounting.executor.query.AccountingRuleQueryExecutor;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.domain.accounting.model.AccountingRule;
import com.lipalater.loan.dto.accounting.rule.AccountingRuleDTO;
import com.lipalater.loan.dto.accounting.rule.PostAccountingRuleRequest;
import com.lipalater.loan.dto.accounting.rule.PutAccountingRuleRequest;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.AccountingRuleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountingRuleServiceImpl implements AccountingRuleService {

  private final AccountingRuleMapper accountingRuleMapper;

  private final AccountingRuleQueryExecutor accountingRuleQueryExecutor;

  private final AccountingRuleDeleteCmdExe accountingRuleDeleteCmdExe;

  private final SynchronousCommandProcessingService<CreateAccountingRuleCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdateAccountingRuleCommand, Result> update;

  private final SynchronousCommandProcessingService<DeleteAccountingRuleCommand, Result> delete;

  @Override
  public SingleResponse<Result> createAccountingRule(
      PostAccountingRuleRequest postAccountingRuleRequest) {
    return create.processAndLogCommand(
        new CreateAccountingRuleCommand(postAccountingRuleRequest));
  }

  @Override
  public SingleResponse<Result> updateAccountingRule(Long id,
      PutAccountingRuleRequest putAccountingRuleRequest) {
    return update.processAndLogCommand(
        new UpdateAccountingRuleCommand(id, putAccountingRuleRequest));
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
    return delete.processAndLogCommand(
        new DeleteAccountingRuleCommand(id));
  }
}
