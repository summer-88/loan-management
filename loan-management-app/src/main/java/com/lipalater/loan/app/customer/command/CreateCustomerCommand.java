package com.lipalater.loan.app.customer.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.customer.info.PostCustomerRequest;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCustomerCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = -8357205651540274858L;

  private final PostCustomerRequest postCustomerRequest;

  public CreateCustomerCommand(PostCustomerRequest postCustomerRequest) {
    this.postCustomerRequest = postCustomerRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CUSTOMER;
  }
}
