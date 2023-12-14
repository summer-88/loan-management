package com.lipalater.loan.app.loan.command;

import com.lipalater.loan.dto.loan.product.PostLoanProductsRequest;
import com.lipalater.loan.dto.shared.Command;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoanProductCreateCommand extends Command {

  @Serial
  private static final long serialVersionUID = 7301474929682122881L;

  private PostLoanProductsRequest postLoanProductsRequest;
}
