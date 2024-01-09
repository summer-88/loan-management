package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.loan.comp.LoanSummaryWrapper;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.domain.loan.model.Money;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;


/**
 * Encapsulates all the summary details of a {@link Loan}.
 * <p>
 * {@link LoanSummary} fields are updated through a scheduled job. see -
 */

public final class LoanSummary implements Serializable {

  @Serial
  private static final long serialVersionUID = 1415945961663717488L;

  // derived totals fields
  private BigDecimal totalPrincipalDisbursed;

  private BigDecimal totalPrincipalRepaid;

  private BigDecimal totalPrincipalWrittenOff;

  private BigDecimal totalPrincipalOutstanding;

  private BigDecimal totalInterestCharged;

  private BigDecimal totalInterestRepaid;

  private BigDecimal totalInterestWaived;

  private BigDecimal totalInterestWrittenOff;

  private BigDecimal totalInterestOutstanding;

  private BigDecimal totalFeeChargesCharged;

  private BigDecimal totalFeeChargesDueAtDisbursement;

  private BigDecimal totalFeeChargesRepaid;

  private BigDecimal totalFeeChargesWaived;

  private BigDecimal totalFeeChargesWrittenOff;

  private BigDecimal totalFeeChargesOutstanding;

  private BigDecimal totalPenaltyChargesCharged;

  private BigDecimal totalPenaltyChargesRepaid;

  private BigDecimal totalPenaltyChargesWaived;

  private BigDecimal totalPenaltyChargesWrittenOff;

  private BigDecimal totalPenaltyChargesOutstanding;

  private BigDecimal totalExpectedRepayment;

  private BigDecimal totalRepayment;

  private BigDecimal totalExpectedCostOfLoan;

  private BigDecimal totalCostOfLoan;

  private BigDecimal totalWaived;

  private BigDecimal totalWrittenOff;

  private BigDecimal totalOutstanding;

  public LoanSummary() {
    //
  }

  private LoanSummary(final BigDecimal totalFeeChargesDueAtDisbursement) {
    this.totalFeeChargesDueAtDisbursement = totalFeeChargesDueAtDisbursement;
  }

  public static LoanSummary create(final BigDecimal totalFeeChargesDueAtDisbursement) {
    return new LoanSummary(totalFeeChargesDueAtDisbursement);
  }

  public void updateTotalFeeChargesDueAtDisbursement(
      final BigDecimal totalFeeChargesDueAtDisbursement) {
    this.totalFeeChargesDueAtDisbursement = totalFeeChargesDueAtDisbursement;
  }

  public Money getTotalFeeChargesDueAtDisbursement(final MonetaryCurrency currency) {
    return Money.of(currency, this.totalFeeChargesDueAtDisbursement);
  }

  public Money getTotalOutstanding(final MonetaryCurrency currency) {
    return Money.of(currency, this.totalOutstanding);
  }

  public void updateFeeChargeOutstanding(final BigDecimal totalFeeChargesOutstanding) {
    this.totalFeeChargesOutstanding = totalFeeChargesOutstanding;
  }

  public void updateFeeChargesWaived(final BigDecimal totalFeeChargesWaived) {
    this.totalFeeChargesWaived = totalFeeChargesWaived;
  }

  public boolean isRepaidInFull(final MonetaryCurrency currency) {
    return getTotalOutstanding(currency).isZero();
  }

  public BigDecimal getTotalInterestCharged() {
    return this.totalInterestCharged;
  }

  public BigDecimal getTotalPrincipalOutstanding() {
    return this.totalPrincipalOutstanding;
  }

  public BigDecimal getTotalInterestOutstanding() {
    return this.totalInterestOutstanding;
  }

  public BigDecimal getTotalFeeChargesOutstanding() {
    return this.totalFeeChargesOutstanding;
  }

  public BigDecimal getTotalPenaltyChargesOutstanding() {
    return this.totalPenaltyChargesOutstanding;
  }

  public BigDecimal getTotalOutstanding() {
    return this.totalOutstanding;
  }

  /**
   * All fields but <code>totalFeeChargesDueAtDisbursement</code> should be reset.
   */
  public void zeroFields() {
    this.totalPrincipalDisbursed = BigDecimal.ZERO;
    this.totalPrincipalRepaid = BigDecimal.ZERO;
    this.totalPrincipalWrittenOff = BigDecimal.ZERO;
    this.totalPrincipalOutstanding = BigDecimal.ZERO;
    this.totalInterestCharged = BigDecimal.ZERO;
    this.totalInterestRepaid = BigDecimal.ZERO;
    this.totalInterestWaived = BigDecimal.ZERO;
    this.totalInterestWrittenOff = BigDecimal.ZERO;
    this.totalInterestOutstanding = BigDecimal.ZERO;
    this.totalFeeChargesCharged = BigDecimal.ZERO;
    this.totalFeeChargesRepaid = BigDecimal.ZERO;
    this.totalFeeChargesWaived = BigDecimal.ZERO;
    this.totalFeeChargesWrittenOff = BigDecimal.ZERO;
    this.totalFeeChargesOutstanding = BigDecimal.ZERO;
    this.totalPenaltyChargesCharged = BigDecimal.ZERO;
    this.totalPenaltyChargesRepaid = BigDecimal.ZERO;
    this.totalPenaltyChargesWaived = BigDecimal.ZERO;
    this.totalPenaltyChargesWrittenOff = BigDecimal.ZERO;
    this.totalPenaltyChargesOutstanding = BigDecimal.ZERO;
    this.totalExpectedRepayment = BigDecimal.ZERO;
    this.totalRepayment = BigDecimal.ZERO;
    this.totalExpectedCostOfLoan = BigDecimal.ZERO;
    this.totalCostOfLoan = BigDecimal.ZERO;
    this.totalWaived = BigDecimal.ZERO;
    this.totalWrittenOff = BigDecimal.ZERO;
    this.totalOutstanding = BigDecimal.ZERO;
  }

  public void updateSummary(final MonetaryCurrency currency, final Money principal,
      final List<LoanRepaymentScheduleInstallment> repaymentScheduleInstallments,
      final LoanSummaryWrapper summaryWrapper,
      final Boolean disbursed, Set<LoanCharge> charges) {

    this.totalPrincipalDisbursed = principal.getAmount();
    this.totalPrincipalRepaid = summaryWrapper.calculateTotalPrincipalRepaid(
        repaymentScheduleInstallments, currency).getAmount();
    this.totalPrincipalWrittenOff = summaryWrapper.calculateTotalPrincipalWrittenOff(
            repaymentScheduleInstallments, currency)
        .getAmount();

    this.totalPrincipalOutstanding = principal.minus(this.totalPrincipalRepaid)
        .minus(this.totalPrincipalWrittenOff).getAmount();

    final Money totalInterestCharged = summaryWrapper.calculateTotalInterestCharged(
        repaymentScheduleInstallments, currency);
    this.totalInterestCharged = totalInterestCharged.getAmount();
    this.totalInterestRepaid = summaryWrapper.calculateTotalInterestRepaid(
        repaymentScheduleInstallments, currency).getAmount();
    this.totalInterestWaived = summaryWrapper.calculateTotalInterestWaived(
        repaymentScheduleInstallments, currency).getAmount();
    this.totalInterestWrittenOff = summaryWrapper.calculateTotalInterestWrittenOff(
        repaymentScheduleInstallments, currency).getAmount();

    this.totalInterestOutstanding = totalInterestCharged.minus(this.totalInterestRepaid)
        .minus(this.totalInterestWaived)
        .minus(this.totalInterestWrittenOff).getAmount();

    final Money totalFeeChargesCharged = summaryWrapper.calculateTotalFeeChargesCharged(
            repaymentScheduleInstallments, currency)
        .plus(this.totalFeeChargesDueAtDisbursement);
    this.totalFeeChargesCharged = totalFeeChargesCharged.getAmount();

    Money totalFeeChargesRepaidAtDisbursement = summaryWrapper.calculateTotalChargesRepaidAtDisbursement(
        charges, currency);
    this.totalFeeChargesRepaid = totalFeeChargesRepaidAtDisbursement.getAmount();

    if (charges != null) {
      this.totalFeeChargesWaived = summaryWrapper.calculateTotalFeeChargesWaived(charges, currency)
          .getAmount();
    } else {
      this.totalFeeChargesWaived = BigDecimal.ZERO;
    }

    this.totalFeeChargesWrittenOff = summaryWrapper.calculateTotalFeeChargesWrittenOff(
            repaymentScheduleInstallments, currency)
        .getAmount();

    this.totalFeeChargesOutstanding = totalFeeChargesCharged.minus(this.totalFeeChargesRepaid)
        .minus(this.totalFeeChargesWaived)
        .minus(this.totalFeeChargesWrittenOff).getAmount();

    final Money totalPenaltyChargesCharged = summaryWrapper.calculateTotalPenaltyChargesCharged(
        repaymentScheduleInstallments,
        currency);
    this.totalPenaltyChargesCharged = totalPenaltyChargesCharged.getAmount();
    this.totalPenaltyChargesRepaid = summaryWrapper.calculateTotalPenaltyChargesRepaid(
            repaymentScheduleInstallments, currency)
        .getAmount();
    this.totalPenaltyChargesWaived = summaryWrapper.calculateTotalPenaltyChargesWaived(
            repaymentScheduleInstallments, currency)
        .getAmount();
    this.totalPenaltyChargesWrittenOff = summaryWrapper.calculateTotalPenaltyChargesWrittenOff(
            repaymentScheduleInstallments, currency)
        .getAmount();

    this.totalPenaltyChargesOutstanding = totalPenaltyChargesCharged.minus(
            this.totalPenaltyChargesRepaid)
        .minus(this.totalPenaltyChargesWaived).minus(this.totalPenaltyChargesWrittenOff)
        .getAmount();

    final Money totalExpectedRepayment = Money.of(currency, this.totalPrincipalDisbursed)
        .plus(this.totalInterestCharged)
        .plus(this.totalFeeChargesCharged).plus(this.totalPenaltyChargesCharged);
    this.totalExpectedRepayment = totalExpectedRepayment.getAmount();

    final Money totalRepayment = Money.of(currency, this.totalPrincipalRepaid)
        .plus(this.totalInterestRepaid)
        .plus(this.totalFeeChargesRepaid).plus(this.totalPenaltyChargesRepaid);
    this.totalRepayment = totalRepayment.getAmount();

    final Money totalExpectedCostOfLoan = Money.of(currency, this.totalInterestCharged)
        .plus(this.totalFeeChargesCharged)
        .plus(this.totalPenaltyChargesCharged);
    this.totalExpectedCostOfLoan = totalExpectedCostOfLoan.getAmount();

    final Money totalCostOfLoan = Money.of(currency, this.totalInterestRepaid)
        .plus(this.totalFeeChargesRepaid)
        .plus(this.totalPenaltyChargesRepaid);
    this.totalCostOfLoan = totalCostOfLoan.getAmount();

    final Money totalWaived = Money.of(currency, this.totalInterestWaived)
        .plus(this.totalFeeChargesWaived)
        .plus(this.totalPenaltyChargesWaived);
    this.totalWaived = totalWaived.getAmount();

    final Money totalWrittenOff = Money.of(currency, this.totalPrincipalWrittenOff)
        .plus(this.totalInterestWrittenOff)
        .plus(this.totalFeeChargesWrittenOff).plus(this.totalPenaltyChargesWrittenOff);
    this.totalWrittenOff = totalWrittenOff.getAmount();

    final Money totalOutstanding = Money.of(currency, this.totalPrincipalOutstanding)
        .plus(this.totalInterestOutstanding)
        .plus(this.totalFeeChargesOutstanding).plus(this.totalPenaltyChargesOutstanding);
    this.totalOutstanding = totalOutstanding.getAmount();
  }

  public BigDecimal getTotalPrincipalDisbursed() {
    return this.totalPrincipalDisbursed;
  }

  public BigDecimal getTotalPrincipalRepaid() {
    return this.totalPrincipalRepaid;
  }

  public BigDecimal getTotalWrittenOff() {
    return this.totalWrittenOff;
  }

  /**
   * @return total interest repaid
   **/
  public BigDecimal getTotalInterestRepaid() {
    return this.totalInterestRepaid;
  }

  public BigDecimal getTotalFeeChargesCharged() {
    return this.totalFeeChargesCharged;
  }

  public BigDecimal getTotalPenaltyChargesCharged() {
    return this.totalPenaltyChargesCharged;
  }

  public BigDecimal getTotalPrincipalWrittenOff() {
    return this.totalPrincipalWrittenOff;
  }

  public BigDecimal getTotalInterestWaived() {
    return this.totalInterestWaived;
  }

  public BigDecimal getTotalFeeChargesRepaid() {
    return this.totalFeeChargesRepaid;
  }

  public BigDecimal getTotalFeeChargesWaived() {
    return this.totalFeeChargesWaived;
  }

  public BigDecimal getTotalPenaltyChargesRepaid() {
    return this.totalPenaltyChargesRepaid;
  }

  public BigDecimal getTotalPenaltyChargesWaived() {
    return this.totalPenaltyChargesWaived;
  }

  public BigDecimal getTotalExpectedRepayment() {
    return this.totalExpectedRepayment;
  }
}
