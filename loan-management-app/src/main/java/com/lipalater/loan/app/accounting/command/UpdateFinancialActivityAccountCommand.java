package com.lipalater.loan.app.accounting.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.accounting.financial.PutFinancialActivityAccountRequest;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateFinancialActivityAccountCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = -6041819121962935452L;

  private final PutFinancialActivityAccountRequest putFinancialActivityAccountRequest;

  public UpdateFinancialActivityAccountCommand(Long id,
      PutFinancialActivityAccountRequest putFinancialActivityAccountRequest) {
    super(id);
    this.putFinancialActivityAccountRequest = putFinancialActivityAccountRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.FINANCIAL_ACTIVITY_ACCOUNT;
  }
}
