package com.lipalater.loan.app.customer.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.customer.blacklist.PostCustomerBlacklistRequest;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCustomerBlacklistCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = 4759058324303162364L;

  private final PostCustomerBlacklistRequest postCustomerBlacklistRequest;

  public CreateCustomerBlacklistCommand(PostCustomerBlacklistRequest postCustomerBlacklistRequest) {
    this.postCustomerBlacklistRequest = postCustomerBlacklistRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CUSTOMER_BLACKLIST;
  }
}
