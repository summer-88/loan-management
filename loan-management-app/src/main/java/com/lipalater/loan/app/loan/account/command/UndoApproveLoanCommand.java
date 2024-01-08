package com.lipalater.loan.app.loan.account.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.account.UndoApproveLoanRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class UndoApproveLoanCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = -4213528776736355812L;

  private final UndoApproveLoanRequest undoApproveLoanRequest;

  public UndoApproveLoanCommand(Long id, UndoApproveLoanRequest undoApproveLoanRequest) {
    super(id);
    this.undoApproveLoanRequest = undoApproveLoanRequest;
  }


  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.UNDO_APPROVE;
  }

}
