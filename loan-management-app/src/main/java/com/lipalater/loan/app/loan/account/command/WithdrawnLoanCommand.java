package com.lipalater.loan.app.loan.account.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.account.WithdrawnByApplicantLoanRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class WithdrawnLoanCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = -2615826619969327941L;
  private final WithdrawnByApplicantLoanRequest withdrawnByApplicantLoanRequest;

  public WithdrawnLoanCommand(Long id,
      WithdrawnByApplicantLoanRequest withdrawnByApplicantLoanRequest) {
    super(id);
    this.withdrawnByApplicantLoanRequest = withdrawnByApplicantLoanRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.WITHDRAWN;
  }

}
