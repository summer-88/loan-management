package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.paymenttype.PostPaymentTypeRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreatePaymentTypeCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = 3576886508131587474L;

  private final PostPaymentTypeRequest postPaymentTypeRequest;

  public CreatePaymentTypeCommand(PostPaymentTypeRequest postPaymentTypeRequest) {
    this.postPaymentTypeRequest = postPaymentTypeRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.PAYMENT_TYPE;
  }
}
