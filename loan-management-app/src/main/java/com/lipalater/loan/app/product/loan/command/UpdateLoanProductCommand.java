package com.lipalater.loan.app.product.loan.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.product.loan.PutLoanProductsRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class UpdateLoanProductCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = 5386208961135438311L;

  private final PutLoanProductsRequest putLoanProductsRequest;

  public UpdateLoanProductCommand(Long id, PutLoanProductsRequest putLoanProductsRequest) {
    super(id);
    this.putLoanProductsRequest = putLoanProductsRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN_PRODUCT;
  }
}
