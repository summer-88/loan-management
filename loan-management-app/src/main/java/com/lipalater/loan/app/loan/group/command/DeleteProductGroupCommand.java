package com.lipalater.loan.app.loan.group.command;

import com.lipalater.loan.app.command.shared.DeleteCommand;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeleteProductGroupCommand extends DeleteCommand {

  @Serial
  private static final long serialVersionUID = -2550866046279364424L;

  public DeleteProductGroupCommand(Long resourceId) {
    super(resourceId);
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.PRODUCT_GROUP;
  }
}
