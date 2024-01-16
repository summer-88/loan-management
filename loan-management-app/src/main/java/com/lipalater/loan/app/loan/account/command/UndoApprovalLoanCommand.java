package com.lipalater.loan.app.loan.account.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.account.UndoApprovalLoanRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class UndoApprovalLoanCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = -4213528776736355812L;

  private final UndoApprovalLoanRequest undoApprovalLoanRequest;

  public UndoApprovalLoanCommand(Long id, UndoApprovalLoanRequest undoApprovalLoanRequest) {
    super(id);
    this.undoApprovalLoanRequest = undoApprovalLoanRequest;
  }


  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.UNDO_APPROVAL;
  }

}
