package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.domain.loan.model.Money;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoanTransactionToRepaymentScheduleMapping extends AuditableModel {

  private LoanTransaction loanTransaction;

  private LoanRepaymentScheduleInstallment installment;

  private BigDecimal principalPortion;

  private BigDecimal interestPortion;

  private BigDecimal feeChargesPortion;

  private BigDecimal penaltyChargesPortion;

  private BigDecimal amount;

  protected LoanTransactionToRepaymentScheduleMapping() {

  }

  private LoanTransactionToRepaymentScheduleMapping(final LoanTransaction loanTransaction,
      final LoanRepaymentScheduleInstallment installment, final BigDecimal principalPortion,
      final BigDecimal interestPortion,
      final BigDecimal feeChargesPortion, final BigDecimal penaltyChargesPortion,
      final BigDecimal amount) {
    this.loanTransaction = loanTransaction;
    this.installment = installment;
    this.principalPortion = principalPortion;
    this.interestPortion = interestPortion;
    this.feeChargesPortion = feeChargesPortion;
    this.penaltyChargesPortion = penaltyChargesPortion;
    this.amount = amount;
  }

  public static LoanTransactionToRepaymentScheduleMapping createFrom(
      final LoanTransaction loanTransaction,
      final LoanRepaymentScheduleInstallment installment, final Money principalPortion,
      final Money interestPortion,
      final Money feeChargesPortion, final Money penaltyChargesPortion) {
    return new LoanTransactionToRepaymentScheduleMapping(loanTransaction, installment,
        defaultToNullIfZero(principalPortion),
        defaultToNullIfZero(interestPortion), defaultToNullIfZero(feeChargesPortion),
        defaultToNullIfZero(penaltyChargesPortion),
        defaultToNullIfZero(principalPortion.plus(interestPortion).plus(feeChargesPortion)
            .plus(penaltyChargesPortion)));
  }

  private static BigDecimal defaultToNullIfZero(final Money value) {
    BigDecimal result = value.getAmount();
    if (value.isZero()) {
      result = null;
    }
    return result;
  }

  private BigDecimal defaultToZeroIfNull(final BigDecimal value) {
    BigDecimal result = value;
    if (value == null) {
      result = BigDecimal.ZERO;
    }
    return result;
  }

  public LoanRepaymentScheduleInstallment getLoanRepaymentScheduleInstallment() {
    return this.installment;
  }

  public void updateComponents(final Money principal, final Money interest, final Money feeCharges,
      final Money penaltyCharges) {
    final MonetaryCurrency currency = principal.getCurrency();
    this.principalPortion = defaultToNullIfZero(getPrincipalPortion(currency).plus(principal));
    this.interestPortion = defaultToNullIfZero(getInterestPortion(currency).plus(interest));
    updateChargesComponents(feeCharges, penaltyCharges);
    updateAmount();
  }

  private void updateAmount() {
    this.amount = defaultToZeroIfNull(getPrincipalPortion()).add(
            defaultToZeroIfNull(getInterestPortion()))
        .add(defaultToZeroIfNull(getFeeChargesPortion()))
        .add(defaultToZeroIfNull(getPenaltyChargesPortion()));
  }

  public void setComponents(final BigDecimal principal, final BigDecimal interest,
      final BigDecimal feeCharges,
      final BigDecimal penaltyCharges) {
    this.principalPortion = principal;
    this.interestPortion = interest;
    this.feeChargesPortion = feeCharges;
    this.penaltyChargesPortion = penaltyCharges;
    updateAmount();
  }

  private void updateChargesComponents(final Money feeCharges, final Money penaltyCharges) {
    final MonetaryCurrency currency = feeCharges.getCurrency();
    this.feeChargesPortion = defaultToNullIfZero(getFeeChargesPortion(currency).plus(feeCharges));
    this.penaltyChargesPortion = defaultToNullIfZero(
        getPenaltyChargesPortion(currency).plus(penaltyCharges));
  }

  public Money getPrincipalPortion(final MonetaryCurrency currency) {
    return Money.of(currency, this.principalPortion);
  }

  public Money getInterestPortion(final MonetaryCurrency currency) {
    return Money.of(currency, this.interestPortion);
  }

  public Money getFeeChargesPortion(final MonetaryCurrency currency) {
    return Money.of(currency, this.feeChargesPortion);
  }

  public Money getPenaltyChargesPortion(final MonetaryCurrency currency) {
    return Money.of(currency, this.penaltyChargesPortion);
  }

  public LoanTransaction getLoanTransaction() {
    return loanTransaction;
  }

  public void setLoanTransaction(LoanTransaction loanTransaction) {
    this.loanTransaction = loanTransaction;
  }

  public BigDecimal getPrincipalPortion() {
    return this.principalPortion;
  }

  public BigDecimal getInterestPortion() {
    return this.interestPortion;
  }

  public BigDecimal getFeeChargesPortion() {
    return this.feeChargesPortion;
  }

  public BigDecimal getPenaltyChargesPortion() {
    return this.penaltyChargesPortion;
  }
}
