package com.lipalater.loan.app.customer.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.customer.identification.PostCustomerIdentificationRequest;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCustomerIdentificationCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = -8357205651540274858L;

  private final PostCustomerIdentificationRequest postCustomerIdentificationRequest;

  public CreateCustomerIdentificationCommand(
      PostCustomerIdentificationRequest postCustomerIdentificationRequest) {
    this.postCustomerIdentificationRequest = postCustomerIdentificationRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CUSTOMER_IDENTIFICATION;
  }
}
