package com.lipalater.loan.app.loan.account.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.account.RejectLoanRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class RejectLoanCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = 5440419974786343062L;
  private final RejectLoanRequest rejectLoanRequest;

  public RejectLoanCommand(Long id, RejectLoanRequest rejectLoanRequest) {
    super(id);
    this.rejectLoanRequest = rejectLoanRequest;
  }
  
  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN;
  }
  
  @Override
  public ActionName getActionName() {
    return ActionName.REJECT;
  }

}
