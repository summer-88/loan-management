package com.lipalater.loan.app.customer.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.customer.blacklist.PutCustomerBlacklistRequest;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCustomerBlacklistCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = 2930008717697377006L;

  private final PutCustomerBlacklistRequest putCustomerBlacklistRequest;

  public UpdateCustomerBlacklistCommand(Long id,
      PutCustomerBlacklistRequest putCustomerBlacklistRequest) {
    super(id);
    this.putCustomerBlacklistRequest = putCustomerBlacklistRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CUSTOMER_BLACKLIST;
  }
}
