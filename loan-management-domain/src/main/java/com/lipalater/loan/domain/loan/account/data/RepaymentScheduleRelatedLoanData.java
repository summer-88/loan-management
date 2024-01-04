package com.lipalater.loan.domain.loan.account.data;

import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Immutable data object representing repayment schedule related information.
 */
public class RepaymentScheduleRelatedLoanData {

  private final LocalDate expectedDisbursementDate;
  private final LocalDate actualDisbursementDate;
  private final CurrencyDto currency;
  private final BigDecimal principal;
  private final BigDecimal netDisbursalAmount;
  private final BigDecimal inArrearsTolerance;
  private final BigDecimal totalFeeChargesAtDisbursement;

  public RepaymentScheduleRelatedLoanData(final LocalDate expectedDisbursementDate,
      final LocalDate actualDisbursementDate,
      final CurrencyDto currency, final BigDecimal principal, final BigDecimal inArrearsTolerance,
      final BigDecimal totalFeeChargesAtDisbursement) {
    this.expectedDisbursementDate = expectedDisbursementDate;
    this.actualDisbursementDate = actualDisbursementDate;
    this.currency = currency;
    this.principal = principal;
    this.inArrearsTolerance = inArrearsTolerance;
    this.totalFeeChargesAtDisbursement = totalFeeChargesAtDisbursement;
    this.netDisbursalAmount = this.principal.subtract(this.totalFeeChargesAtDisbursement);
  }

  public LocalDate disbursementDate() {
    LocalDate disbursementDate = this.expectedDisbursementDate;
    if (this.actualDisbursementDate != null) {
      disbursementDate = this.actualDisbursementDate;
    }
    return disbursementDate;
  }

  public BigDecimal amount() {
    return this.principal;
  }

  public boolean isDisbursed() {
    return this.actualDisbursementDate != null;
  }

  public CurrencyDto getCurrency() {
    return this.currency;
  }

  public BigDecimal getInArrearsTolerance() {
    return this.inArrearsTolerance;
  }

  public BigDecimal getTotalFeeChargesAtDisbursement() {
    return this.totalFeeChargesAtDisbursement;
  }

  public DisbursementData disbursementData() {
    BigDecimal waivedChargeAmount = null;
    return new DisbursementData(null, this.expectedDisbursementDate, this.actualDisbursementDate,
        this.principal,
        this.netDisbursalAmount, null, null, waivedChargeAmount);
  }
}
