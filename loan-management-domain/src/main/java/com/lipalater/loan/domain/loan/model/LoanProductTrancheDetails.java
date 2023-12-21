package com.lipalater.loan.domain.loan.model;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class LoanProductTrancheDetails implements Serializable {

  @Serial
  private static final long serialVersionUID = -3215876345595207357L;

  private boolean multiDisburseLoan;

  private Integer maxTrancheCount;

  private BigDecimal outstandingLoanBalance;

  public LoanProductTrancheDetails(final boolean multiDisburseLoan, final Integer maxTrancheCount,
      final BigDecimal outstandingLoanBalance) {
    this.multiDisburseLoan = multiDisburseLoan;
    this.maxTrancheCount = maxTrancheCount;
    this.outstandingLoanBalance = outstandingLoanBalance;
  }

}
