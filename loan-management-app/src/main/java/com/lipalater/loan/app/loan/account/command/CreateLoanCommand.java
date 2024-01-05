package com.lipalater.loan.app.loan.account.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.account.PostLoansRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class CreateLoanCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = 1573595671730052746L;

  private final PostLoansRequest postLoansRequest;

  public CreateLoanCommand(PostLoansRequest postLoansRequest) {
    this.postLoansRequest = postLoansRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN;
  }
}
