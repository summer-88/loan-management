package com.lipalater.loan.app.loan.account.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.account.UndoWithdrawnByApplicantLoanRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class UndoWithdrawnLoanCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = -5270033682403159376L;

  private final UndoWithdrawnByApplicantLoanRequest undoWithdrawnByApplicantLoanRequest;

  public UndoWithdrawnLoanCommand(Long id,
      UndoWithdrawnByApplicantLoanRequest undoWithdrawnByApplicantLoanRequest) {
    super(id);
    this.undoWithdrawnByApplicantLoanRequest = undoWithdrawnByApplicantLoanRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.UNDO_WITHDRAW;
  }

}
