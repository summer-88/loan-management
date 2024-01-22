package com.lipalater.loan.dto.product.loan.data;

import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoanProductConfigurableAttributesData implements Serializable {

  @Serial
  private static final long serialVersionUID = 5808232167092848476L;
  private final Long id;
  private final Long productId;
  private Boolean amortizationType;
  private Boolean interestType;
  private Boolean transactionProcessingStrategy;
  private Boolean interestCalculationPeriodType;
  private Boolean inArrearsTolerance;
  private Boolean repaymentEvery;
  private Boolean graceOnPrincipalAndInterestPayment;
  private Boolean graceOnArrearsAgeing;
}
