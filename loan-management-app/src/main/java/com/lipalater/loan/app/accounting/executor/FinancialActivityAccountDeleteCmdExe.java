package com.lipalater.loan.app.accounting.executor;

import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.accounting.model.FinancialActivityAccount;
import com.lipalater.loan.domain.accounting.repository.FinancialActivityAccountRepository;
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
public class FinancialActivityAccountDeleteCmdExe extends
    SynchronousCommandExecutor<CommonDeleteCommand, Result> {

  private final FinancialActivityAccountRepository financialActivityAccountRepository;

  @Override
  public SingleResponse<Result> handler(CommonDeleteCommand cmd) {
    FinancialActivityAccount financialActivityAccount = financialActivityAccountRepository.find(
            cmd.getId())
        .orElseThrow(
            () -> ExceptionFactory.notFound(EntityName.FINANCIAL_ACTIVITY_ACCOUNT, cmd.getId()));

    return SingleResponse.of(
        Result.builder()
            .resourceId(financialActivityAccountRepository.delete(financialActivityAccount.getId()))
            .build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.DELETE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.FINANCIAL_ACTIVITY_ACCOUNT;
  }
}
