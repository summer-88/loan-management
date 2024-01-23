package com.lipalater.loan.app.product.charge.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.product.charge.PutChargeProductRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class UpdateChargeProductCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = 7054735572254915937L;

  private final PutChargeProductRequest putChargeProductRequest;

  public UpdateChargeProductCommand(Long id, PutChargeProductRequest putChargeProductRequest) {
    super(id);
    this.putChargeProductRequest = putChargeProductRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CHARGE_PRODUCT;
  }
}
