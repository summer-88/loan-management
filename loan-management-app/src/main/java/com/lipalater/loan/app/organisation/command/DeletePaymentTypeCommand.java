package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.app.command.shared.DeleteCommand;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeletePaymentTypeCommand extends DeleteCommand {

  @Serial
  private static final long serialVersionUID = 1490380145918834069L;

  public DeletePaymentTypeCommand(Long resourceId) {
    super(resourceId);
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.PAYMENT_TYPE;
  }
}
