package com.lipalater.loan.app.product.loan.command;

import com.lipalater.loan.app.command.shared.DeleteCommand;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;

public class DeleteLoanProductCommand extends DeleteCommand {

  @Serial
  private static final long serialVersionUID = -328857869960545670L;

  public DeleteLoanProductCommand(Long resourceId) {
    super(resourceId);
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN_PRODUCT;
  }
}
