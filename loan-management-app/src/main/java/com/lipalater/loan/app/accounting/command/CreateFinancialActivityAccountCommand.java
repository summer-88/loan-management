package com.lipalater.loan.app.accounting.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.accounting.financial.PostFinancialActivityAccountRequest;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateFinancialActivityAccountCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = -463153848164379120L;

  private final PostFinancialActivityAccountRequest postFinancialActivityAccountRequest;

  public CreateFinancialActivityAccountCommand(
      PostFinancialActivityAccountRequest postFinancialActivityAccountRequest) {
    this.postFinancialActivityAccountRequest = postFinancialActivityAccountRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.FINANCIAL_ACTIVITY_ACCOUNT;
  }
}

