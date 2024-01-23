package com.lipalater.loan.app.product.loan.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.product.loan.PostLoanProductsRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class CreateLoanProductCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = 7301474929682122881L;

  private final PostLoanProductsRequest postLoanProductsRequest;

  public CreateLoanProductCommand(PostLoanProductsRequest postLoanProductsRequest) {
    this.postLoanProductsRequest = postLoanProductsRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN_PRODUCT;
  }
}
