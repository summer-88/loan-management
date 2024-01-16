package com.lipalater.loan.app.loan.account.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.account.UndoRejectLoanRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class UndoRejectLoanCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = -2006746208319976325L;

  private final UndoRejectLoanRequest undoRejectLoanRequest;

  public UndoRejectLoanCommand(Long id, UndoRejectLoanRequest undoRejectLoanRequest) {
    super(id);
    this.undoRejectLoanRequest = undoRejectLoanRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.UNDO_REJECT;
  }

}
