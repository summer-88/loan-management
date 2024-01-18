package com.lipalater.loan.app.loan.group.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.product.group.PostProductGroupRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateProductGroupCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = -456472499821669598L;

  private final PostProductGroupRequest postProductGroupRequest;

  public CreateProductGroupCommand(PostProductGroupRequest postProductGroupRequest) {
    this.postProductGroupRequest = postProductGroupRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.PRODUCT_GROUP;
  }
}