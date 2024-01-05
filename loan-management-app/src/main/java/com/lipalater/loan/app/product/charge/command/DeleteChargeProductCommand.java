package com.lipalater.loan.app.product.charge.command;

import com.lipalater.loan.app.command.shared.DeleteCommand;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;

public class DeleteChargeProductCommand extends DeleteCommand {

  @Serial
  private static final long serialVersionUID = 1490380145918834069L;

  public DeleteChargeProductCommand(Long resourceId) {
    super(resourceId);
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CHARGE_PRODUCT;
  }
}
