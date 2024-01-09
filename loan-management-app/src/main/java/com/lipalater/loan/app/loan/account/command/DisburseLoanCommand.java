package com.lipalater.loan.app.loan.account.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.account.DisburseLoanRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class DisburseLoanCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = 4305534213591243511L;
  private final DisburseLoanRequest disburseLoanRequest;

  public DisburseLoanCommand(Long id, DisburseLoanRequest disburseLoanRequest) {
    super(id);
    this.disburseLoanRequest = disburseLoanRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.DISBURSE;
  }

}
