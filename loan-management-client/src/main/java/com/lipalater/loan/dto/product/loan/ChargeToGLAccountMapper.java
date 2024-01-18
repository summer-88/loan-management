package com.lipalater.loan.dto.product.loan;

import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChargeToGLAccountMapper implements Serializable {

  @Serial
  private static final long serialVersionUID = -2382191322561713032L;

  private Long chargeId;

  private Long incomeAccountId;

}
