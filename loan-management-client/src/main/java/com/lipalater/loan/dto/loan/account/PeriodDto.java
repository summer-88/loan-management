package com.lipalater.loan.dto.loan.account;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PeriodDto")
public class PeriodDto implements Serializable {

  @Serial
  private static final long serialVersionUID = -8190799505931375133L;

  private Integer period;

  private LocalDate fromDate;

  private LocalDate dueDate;

  private Long daysInPeriod;

  private LocalDate obligationsMetOnDate;

  private Boolean complete;

  private BigDecimal principalDisbursed;

  private BigDecimal principalDue;

  private BigDecimal principalLoanBalanceOutstanding;

  private BigDecimal interestDue;

  private BigDecimal feeChargesDue;

  private BigDecimal penaltyChargesDue;

  private BigDecimal totalDueForPeriod;

  private BigDecimal totalPaidForPeriod;

  private BigDecimal totalOutstandingForPeriod;
}
