package com.lipalater.loan.domain.loan.product.model;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoanProductTrancheDetails implements Serializable {

  @Serial
  private static final long serialVersionUID = -3215876345595207357L;

  private boolean multiDisburseLoan;

  private Integer maxTrancheCount;

  private BigDecimal outstandingLoanBalance;

}
