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
@Schema(description = "LoanSummaryInfoDto")
public class  LoanSummaryInfoDto implements Serializable {

  @Serial
  private static final long serialVersionUID = -8194467839013797752L;

  private Integer loanCycle;

  private Integer loanProductCycle;

  private BigDecimal amountInArrears;

  private BigDecimal timelyRepayments;

  private Long daysInArrears;

  private LocalDate dateDisbursed;

  private LocalDate lastPaymentDate;

  private BigDecimal lastPaymentAmount;

  private LocalDate nextPaymentDate;

  private BigDecimal nextPaymentAmount;

  private LocalDate finalPaymentExpected;

  // --- money table

  private BigDecimal totalPrincipalDisbursed;

  private BigDecimal totalPrincipalRepaid;

  private BigDecimal totalPrincipalOutstanding;

  private BigDecimal totalPrincipalOverdue;

  private BigDecimal totalInterestCharged;

  private BigDecimal totalInterestRepaid;

  private BigDecimal totalInterestOutstanding;

  private BigDecimal totalInterestOverdue;

  private BigDecimal totalFeeChargesCharged;

  private BigDecimal totalFeeChargesRepaid;

  private BigDecimal totalFeeChargesOutstanding;

  private BigDecimal totalFeeChargesOverdue;

  private BigDecimal totalPenaltyChargesCharged;

  private BigDecimal totalPenaltyChargesRepaid;

  private BigDecimal totalPenaltyChargesOutstanding;

  private BigDecimal totalPenaltyChargesOverdue;

  private BigDecimal totalContract;

  private BigDecimal totalPaid;

  private BigDecimal totalOutstanding;

  private BigDecimal totalOverdue;

  private Boolean isNpa;
}
