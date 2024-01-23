package com.lipalater.loan.app.product.charge.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.product.charge.PostChargeProductRequest;
import java.io.Serial;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CreateChargeProductCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = 7054735572254915937L;

  private PostChargeProductRequest postChargeProductRequest;

  @Override
  public EntityName getEntityName() {
    return EntityName.CHARGE_PRODUCT;
  }
}
