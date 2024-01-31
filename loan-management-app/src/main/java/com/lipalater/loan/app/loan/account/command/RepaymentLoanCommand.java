package com.lipalater.loan.app.loan.account.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.account.RepaymentLoanRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class RepaymentLoanCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = 3919259972091652104L;
  private final RepaymentLoanRequest repaymentLoanRequest;

  public RepaymentLoanCommand(Long id, RepaymentLoanRequest repaymentLoanRequest) {
    super(id);
    this.repaymentLoanRequest = repaymentLoanRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.REPAYMENT;
  }

}
