package com.lipalater.loan.app.loan.account.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.account.UndoDisburseLoanRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class UndoDisburseLoanCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = -5373493218012822558L;
  private final UndoDisburseLoanRequest undoDisburseLoanRequest;

  public UndoDisburseLoanCommand(Long id, UndoDisburseLoanRequest undoDisburseLoanRequest) {
    super(id);
    this.undoDisburseLoanRequest = undoDisburseLoanRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.UNDO_DISBURSE;
  }

}
