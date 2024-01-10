package com.lipalater.loan.app.customer.command;

import com.lipalater.loan.app.command.shared.DeleteCommand;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeleteCustomerBlacklistCommand extends DeleteCommand {

  @Serial
  private static final long serialVersionUID = -4628056130711742584L;

  public DeleteCustomerBlacklistCommand(Long resourceId) {
    super(resourceId);
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CUSTOMER_BLACKLIST;
  }
}
