package com.lipalater.loan.app.accounting.executor;

import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.accounting.model.AccountingRule;
import com.lipalater.loan.domain.accounting.repository.AccountingRuleRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.CommonDeleteCommand;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AccountingRuleDeleteCmdExe extends
    SynchronousCommandExecutor<CommonDeleteCommand, Result> {

  private final AccountingRuleRepository accountingRuleRepository;

  @Override
  public SingleResponse<Result> handler(CommonDeleteCommand cmd) {
    AccountingRule accountingRule = accountingRuleRepository.find(cmd.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.GL_ACCOUNT, cmd.getId()));

    return SingleResponse.of(
        Result.builder()
            .resourceId(accountingRuleRepository.delete(accountingRule.getId()))
            .build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.DELETE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.ACCOUNTING_RULE;
  }
}
