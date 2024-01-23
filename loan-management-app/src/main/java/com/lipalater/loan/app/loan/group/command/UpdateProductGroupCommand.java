package com.lipalater.loan.app.loan.group.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.product.group.PutProductGroupRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateProductGroupCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = 7366309413952861291L;

  private final PutProductGroupRequest putProductGroupRequest;

  public UpdateProductGroupCommand(Long id, PutProductGroupRequest putProductGroupRequest) {
    super(id);
    this.putProductGroupRequest = putProductGroupRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.PRODUCT_GROUP;
  }
}
