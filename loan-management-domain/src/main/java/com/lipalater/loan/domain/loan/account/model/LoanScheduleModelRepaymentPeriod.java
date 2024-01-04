package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.loan.account.data.LoanSchedulePeriodData;
import com.lipalater.loan.domain.loan.model.Money;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;


/**
 * Domain representation of a Loan Schedule Repayment Period (not used for persistence)
 */
public final class LoanScheduleModelRepaymentPeriod implements LoanScheduleModelPeriod {

  private final int periodNumber;
  private final LocalDate fromDate;
  private final LocalDate dueDate;
  private final Money outstandingLoanBalance;
  private final boolean recalculatedInterestComponent;
  private final Set<LoanInterestRecalculationAdditionalDetails> loanCompoundingDetails = new HashSet<>();
  BigDecimal rescheduleInterestPortion;
  private Money principalDue;
  private Money interestDue;
  private Money feeChargesDue;
  private Money penaltyChargesDue;
  private Money totalDue;
  private boolean isEMIFixedSpecificToInstallment = false;

  public LoanScheduleModelRepaymentPeriod(final int periodNumber, final LocalDate fromDate,
      final LocalDate dueDate,
      final Money principalDue, final Money outstandingLoanBalance, final Money interestDue,
      final Money feeChargesDue,
      final Money penaltyChargesDue, final Money totalDue,
      final boolean recalculatedInterestComponent) {
    this.periodNumber = periodNumber;
    this.fromDate = fromDate;
    this.dueDate = dueDate;
    this.principalDue = principalDue;
    this.outstandingLoanBalance = outstandingLoanBalance;
    this.interestDue = interestDue;
    this.feeChargesDue = feeChargesDue;
    this.penaltyChargesDue = penaltyChargesDue;
    this.totalDue = totalDue;
    this.recalculatedInterestComponent = recalculatedInterestComponent;
  }

  public static LoanScheduleModelRepaymentPeriod repayment(final int periodNumber,
      final LocalDate startDate,
      final LocalDate scheduledDueDate, final Money principalDue,
      final Money outstandingLoanBalance, final Money interestDue,
      final Money feeChargesDue, final Money penaltyChargesDue, final Money totalDue,
      boolean recalculatedInterestComponent) {

    return new LoanScheduleModelRepaymentPeriod(periodNumber, startDate, scheduledDueDate,
        principalDue, outstandingLoanBalance,
        interestDue, feeChargesDue, penaltyChargesDue, totalDue, recalculatedInterestComponent);
  }

  @Override
  public LoanSchedulePeriodData toData() {
    return LoanSchedulePeriodData.repaymentOnlyPeriod(this.periodNumber, this.fromDate,
        this.dueDate, this.principalDue.getAmount(),
        this.outstandingLoanBalance.getAmount(), this.interestDue.getAmount(),
        this.feeChargesDue.getAmount(),
        this.penaltyChargesDue.getAmount(), this.totalDue.getAmount(),
        this.principalDue.plus(this.interestDue).getAmount());
  }

  @Override
  public boolean isRepaymentPeriod() {
    return true;
  }

  @Override
  public Integer periodNumber() {
    return this.periodNumber;
  }

  @Override
  public LocalDate periodFromDate() {
    return this.fromDate;
  }

  @Override
  public LocalDate periodDueDate() {
    return this.dueDate;
  }

  @Override
  public BigDecimal principalDue() {
    BigDecimal value = null;
    if (this.principalDue != null) {
      value = this.principalDue.getAmount();
    }

    return value;
  }

  @Override
  public BigDecimal interestDue() {
    BigDecimal value = null;
    if (this.interestDue != null) {
      value = this.interestDue.getAmount();
    }

    return value;
  }

  @Override
  public BigDecimal feeChargesDue() {
    BigDecimal value = null;
    if (this.feeChargesDue != null) {
      value = this.feeChargesDue.getAmount();
    }

    return value;
  }

  @Override
  public BigDecimal penaltyChargesDue() {
    BigDecimal value = null;
    if (this.penaltyChargesDue != null) {
      value = this.penaltyChargesDue.getAmount();
    }

    return value;
  }

  @Override
  public void addLoanCharges(BigDecimal feeCharge, BigDecimal penaltyCharge) {
    this.feeChargesDue = this.feeChargesDue.plus(feeCharge);
    this.penaltyChargesDue = this.penaltyChargesDue.plus(penaltyCharge);
    this.totalDue = this.totalDue.plus(feeCharge).plus(penaltyCharge);
  }

  @Override
  public void addPrincipalAmount(final Money principalDue) {
    this.principalDue = this.principalDue.plus(principalDue);
    this.totalDue = this.totalDue.plus(principalDue);
  }

  @Override
  public boolean isRecalculatedInterestComponent() {
    return this.recalculatedInterestComponent;
  }

  @Override
  public void addInterestAmount(Money interestDue) {
    this.interestDue = this.interestDue.plus(interestDue);
    this.totalDue = this.totalDue.plus(interestDue);
  }

  @Override
  public Set<LoanInterestRecalculationAdditionalDetails> getLoanCompoundingDetails() {
    return this.loanCompoundingDetails;
  }

  @Override
  public boolean isEMIFixedSpecificToInstallment() {
    return this.isEMIFixedSpecificToInstallment;
  }

  @Override
  public void setEMIFixedSpecificToInstallmentTrue() {
    this.isEMIFixedSpecificToInstallment = true;
  }

  @Override
  public void setRescheduleInterestPortion(BigDecimal rescheduleInterestPortion) {
    this.rescheduleInterestPortion = rescheduleInterestPortion;
  }

  @Override
  public BigDecimal rescheduleInterestPortion() {
    return this.rescheduleInterestPortion;
  }
}
