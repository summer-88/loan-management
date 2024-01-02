package com.lipalater.loan.app.accounting.executor;

import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.dto.accounting.accrual.PeriodicAccrualCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AccrualPeriodicCmdExe extends
    SynchronousCommandExecutor<PeriodicAccrualCommand, Result> {

  @Override
  public SingleResponse<Result> handler(PeriodicAccrualCommand cmd) {
    return null;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.EXECUTE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.PERIODIC_ACCRUAL_ACCOUNTING;
  }
}
