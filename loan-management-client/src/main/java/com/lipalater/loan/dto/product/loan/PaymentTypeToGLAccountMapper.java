package com.lipalater.loan.dto.product.loan;

import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentTypeToGLAccountMapper implements Serializable {

  @Serial
  private static final long serialVersionUID = -4724362238942310007L;

  private Long paymentTypeId;

  private Long fundSourceAccountId;

}
