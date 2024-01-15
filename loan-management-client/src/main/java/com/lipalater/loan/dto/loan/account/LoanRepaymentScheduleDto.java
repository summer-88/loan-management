package com.lipalater.loan.dto.loan.account;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "LoanRepaymentScheduleDto")
public class LoanRepaymentScheduleDto implements Serializable {

  @Serial
  private static final long serialVersionUID = -1140457971396426473L;

  private Long loanTermInDays;

  private BigDecimal totalPrincipalDisbursed;

  private BigDecimal totalPrincipalDue;

  private BigDecimal totalInterestCharged;

  private BigDecimal totalFeeChargesCharged;

  private BigDecimal totalPenaltyChargesCharged;

  private BigDecimal totalRepaymentExpected;

  private BigDecimal totalRepayment;

  private BigDecimal totalOutstanding;

  private List<PeriodDto> periods = new ArrayList<>();
}
