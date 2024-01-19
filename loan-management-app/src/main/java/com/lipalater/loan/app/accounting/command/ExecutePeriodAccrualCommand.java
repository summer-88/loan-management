package com.lipalater.loan.app.accounting.command;

import com.lipalater.loan.dto.accounting.accrual.PostPeriodicAccrualRequest;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.Command;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExecutePeriodAccrualCommand extends Command {

  @Serial
  private static final long serialVersionUID = -2328302901552435611L;

  private final PostPeriodicAccrualRequest postPeriodicAccrualRequest;

  public ExecutePeriodAccrualCommand(PostPeriodicAccrualRequest postPeriodicAccrualRequest) {
    this.postPeriodicAccrualRequest = postPeriodicAccrualRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.ACCRUAL;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.EXECUTE;
  }
}
