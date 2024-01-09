package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.paymenttype.PutPaymentTypeRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdatePaymentTypeCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = 6866919945018377404L;

  private final PutPaymentTypeRequest putPaymentTypeRequest;

  public UpdatePaymentTypeCommand(Long id, PutPaymentTypeRequest putPaymentTypeRequest) {
    super(id);
    this.putPaymentTypeRequest = putPaymentTypeRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.PAYMENT_TYPE;
  }
}
