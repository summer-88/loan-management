package com.lipalater.loan.app.loan.account.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.account.UndoDisbursalLoanRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class UndoDisbursalLoanCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = -5373493218012822558L;
  private final UndoDisbursalLoanRequest undoDisbursalLoanRequest;

  public UndoDisbursalLoanCommand(Long id, UndoDisbursalLoanRequest undoDisbursalLoanRequest) {
    super(id);
    this.undoDisbursalLoanRequest = undoDisbursalLoanRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.UNDO_DISBURSAL;
  }

}
