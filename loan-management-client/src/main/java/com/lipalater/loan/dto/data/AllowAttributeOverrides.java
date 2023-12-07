package com.lipalater.loan.dto.data;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AllowAttributeOverrides implements Serializable {

  @Serial
  private static final long serialVersionUID = 8218486527878888955L;

  @Schema(example = "true")
  private boolean amortizationType;
  @Schema(example = "true")
  private boolean interestType;
  @Schema(example = "true")
  private boolean transactionProcessingStrategyCode;
  @Schema(example = "true")
  private boolean interestCalculationPeriodType;
  @Schema(example = "true")
  private boolean inArrearsTolerance;
  @Schema(example = "true")
  private boolean repaymentEvery;
  @Schema(example = "true")
  private boolean graceOnPrincipalAndInterestPayment;
  @Schema(example = "true")
  private boolean graceOnArrearsAgeing;
}
