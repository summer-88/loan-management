package com.lipalater.loan.app.accounting.command;

import com.lipalater.loan.app.command.shared.DeleteCommand;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeleteFinancialActivityAccountCommand extends DeleteCommand {

  @Serial
  private static final long serialVersionUID = 3755805929152068237L;

  public DeleteFinancialActivityAccountCommand(Long id) {
    super(id);
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.FINANCIAL_ACTIVITY_ACCOUNT;
  }
}
