package com.lipalater.loan.domain.loan.account.model.transactionprocessor.impl;

import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import com.lipalater.loan.domain.loan.account.model.LoanTransactionToRepaymentScheduleMapping;
import com.lipalater.loan.domain.loan.account.model.transactionprocessor.AbstractLoanRepaymentScheduleTransactionProcessor;
import com.lipalater.loan.domain.loan.account.model.transactionprocessor.LoanRepaymentScheduleTransactionProcessor;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.domain.loan.model.Money;
import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import java.time.LocalDate;
import java.util.List;


/**
 * This {@link LoanRepaymentScheduleTransactionProcessor} defaults to having the payment order of
 * Interest first, then principal, penalties and fees.
 */
public class EarlyPaymentLoanRepaymentScheduleTransactionProcessor extends
    AbstractLoanRepaymentScheduleTransactionProcessor {

  /**
   * For early/'in advance' repayments, pay off in the same way as on-time payments, interest first,
   * principal, penalties and charges.
   */
  @SuppressWarnings("unused")
  @Override
  protected Money handleTransactionThatIsPaymentInAdvanceOfInstallment(
      final LoanRepaymentScheduleInstallment currentInstallment,
      final List<LoanRepaymentScheduleInstallment> installments,
      final LoanTransaction loanTransaction,
      final LocalDate transactionDate, final Money paymentInAdvance,
      final List<LoanTransactionToRepaymentScheduleMapping> transactionMappings) {

    final MonetaryCurrency currency = paymentInAdvance.getCurrency();
    Money transactionAmountRemaining = paymentInAdvance;
    Money principalPortion = Money.zero(transactionAmountRemaining.getCurrency());
    Money interestPortion = Money.zero(transactionAmountRemaining.getCurrency());
    Money feeChargesPortion = Money.zero(transactionAmountRemaining.getCurrency());
    Money penaltyChargesPortion = Money.zero(transactionAmountRemaining.getCurrency());

    if (loanTransaction.isChargesWaiver()) {
      penaltyChargesPortion = currentInstallment.waivePenaltyChargesComponent(transactionDate,
          loanTransaction.getPenaltyChargesPortion(currency));
      transactionAmountRemaining = transactionAmountRemaining.minus(penaltyChargesPortion);

      feeChargesPortion = currentInstallment.waiveFeeChargesComponent(transactionDate,
          loanTransaction.getFeeChargesPortion(currency));
      transactionAmountRemaining = transactionAmountRemaining.minus(feeChargesPortion);

    } else if (loanTransaction.isInterestWaiver()) {
      interestPortion = currentInstallment.waiveInterestComponent(transactionDate,
          transactionAmountRemaining);
      transactionAmountRemaining = transactionAmountRemaining.minus(interestPortion);

      loanTransaction.updateComponents(principalPortion, interestPortion, feeChargesPortion,
          penaltyChargesPortion);
    } else if (loanTransaction.isChargePayment()) {
      if (loanTransaction.isPenaltyPayment()) {
        penaltyChargesPortion = currentInstallment.payPenaltyChargesComponent(transactionDate,
            transactionAmountRemaining);
        transactionAmountRemaining = transactionAmountRemaining.minus(penaltyChargesPortion);
      } else {
        feeChargesPortion = currentInstallment.payFeeChargesComponent(transactionDate,
            transactionAmountRemaining);
        transactionAmountRemaining = transactionAmountRemaining.minus(feeChargesPortion);
      }
      loanTransaction.updateComponents(principalPortion, interestPortion, feeChargesPortion,
          penaltyChargesPortion);
    } else {

      // Only allocate to principal:
      principalPortion = currentInstallment.payPrincipalComponent(transactionDate,
          transactionAmountRemaining);
      transactionAmountRemaining = transactionAmountRemaining.minus(principalPortion);

      loanTransaction.updateComponents(principalPortion, interestPortion, feeChargesPortion,
          penaltyChargesPortion);
    }
    if (principalPortion.plus(interestPortion).plus(feeChargesPortion).plus(penaltyChargesPortion)
        .isGreaterThanZero()) {
      transactionMappings.add(
          LoanTransactionToRepaymentScheduleMapping.createFrom(loanTransaction, currentInstallment,
              principalPortion, interestPortion, feeChargesPortion, penaltyChargesPortion));
    }
    return transactionAmountRemaining;

  }

  /**
   * For late repayments, pay off in the same way as on-time payments, interest first then
   * principal.
   */
  @SuppressWarnings("unused")
  @Override
  protected Money handleTransactionThatIsALateRepaymentOfInstallment(
      final LoanRepaymentScheduleInstallment currentInstallment,
      final List<LoanRepaymentScheduleInstallment> installments,
      final LoanTransaction loanTransaction,
      final Money transactionAmountUnprocessed,
      List<LoanTransactionToRepaymentScheduleMapping> transactionMappings) {

    return handleTransactionThatIsOnTimePaymentOfInstallment(currentInstallment, loanTransaction,
        transactionAmountUnprocessed,
        transactionMappings);
  }

  /**
   * For normal on-time repayments, pays off interest first, then principal.
   */
  @Override
  protected Money handleTransactionThatIsOnTimePaymentOfInstallment(
      final LoanRepaymentScheduleInstallment currentInstallment,
      final LoanTransaction loanTransaction, final Money transactionAmountUnprocessed,
      final List<LoanTransactionToRepaymentScheduleMapping> transactionMappings) {

    final LocalDate transactionDate = loanTransaction.getTransactionDate();
    final MonetaryCurrency currency = transactionAmountUnprocessed.getCurrency();
    Money transactionAmountRemaining = transactionAmountUnprocessed;
    Money principalPortion = Money.zero(transactionAmountRemaining.getCurrency());
    Money interestPortion = Money.zero(transactionAmountRemaining.getCurrency());
    Money feeChargesPortion = Money.zero(transactionAmountRemaining.getCurrency());
    Money penaltyChargesPortion = Money.zero(transactionAmountRemaining.getCurrency());

    if (loanTransaction.isChargesWaiver()) {
      // zero this type of transaction and ignore it for now.
      transactionAmountRemaining = Money.zero(currency);
    } else if (loanTransaction.isInterestWaiver()) {
      interestPortion = currentInstallment.waiveInterestComponent(transactionDate,
          transactionAmountRemaining);
      transactionAmountRemaining = transactionAmountRemaining.minus(interestPortion);

      loanTransaction.updateComponents(principalPortion, interestPortion, feeChargesPortion,
          penaltyChargesPortion);
    } else if (loanTransaction.isChargePayment()) {
      if (loanTransaction.isPenaltyPayment()) {
        penaltyChargesPortion = currentInstallment.payPenaltyChargesComponent(transactionDate,
            transactionAmountRemaining);
        transactionAmountRemaining = transactionAmountRemaining.minus(penaltyChargesPortion);
      } else {
        feeChargesPortion = currentInstallment.payFeeChargesComponent(transactionDate,
            transactionAmountRemaining);
        transactionAmountRemaining = transactionAmountRemaining.minus(feeChargesPortion);
      }
      loanTransaction.updateComponents(principalPortion, interestPortion, feeChargesPortion,
          penaltyChargesPortion);
    } else {
      interestPortion = currentInstallment.payInterestComponent(transactionDate,
          transactionAmountRemaining);
      transactionAmountRemaining = transactionAmountRemaining.minus(interestPortion);

      principalPortion = currentInstallment.payPrincipalComponent(transactionDate,
          transactionAmountRemaining);
      transactionAmountRemaining = transactionAmountRemaining.minus(principalPortion);

      penaltyChargesPortion = currentInstallment.payPenaltyChargesComponent(transactionDate,
          transactionAmountRemaining);
      transactionAmountRemaining = transactionAmountRemaining.minus(penaltyChargesPortion);

      feeChargesPortion = currentInstallment.payFeeChargesComponent(transactionDate,
          transactionAmountRemaining);
      transactionAmountRemaining = transactionAmountRemaining.minus(feeChargesPortion);

      loanTransaction.updateComponents(principalPortion, interestPortion, feeChargesPortion,
          penaltyChargesPortion);
    }
    if (principalPortion.plus(interestPortion).plus(feeChargesPortion).plus(penaltyChargesPortion)
        .isGreaterThanZero()) {
      transactionMappings.add(
          LoanTransactionToRepaymentScheduleMapping.createFrom(loanTransaction, currentInstallment,
              principalPortion, interestPortion, feeChargesPortion, penaltyChargesPortion));
    }
    return transactionAmountRemaining;
  }

  @Override
  protected Money handleRefundTransactionPaymentOfInstallment(
      final LoanRepaymentScheduleInstallment currentInstallment,
      final LoanTransaction loanTransaction, final Money transactionAmountUnprocessed,
      List<LoanTransactionToRepaymentScheduleMapping> transactionMappings) {

    final LocalDate transactionDate = loanTransaction.getTransactionDate();
    // final MonetaryCurrency currency =
    // transactionAmountUnprocessed.getCurrency();
    Money transactionAmountRemaining = transactionAmountUnprocessed;
    Money principalPortion = Money.zero(transactionAmountRemaining.getCurrency());
    Money interestPortion = Money.zero(transactionAmountRemaining.getCurrency());
    Money feeChargesPortion = Money.zero(transactionAmountRemaining.getCurrency());
    Money penaltyChargesPortion = Money.zero(transactionAmountRemaining.getCurrency());

    if (transactionAmountRemaining.isGreaterThanZero()) {
      feeChargesPortion = currentInstallment.unpayFeeChargesComponent(transactionDate,
          transactionAmountRemaining);
      transactionAmountRemaining = transactionAmountRemaining.minus(feeChargesPortion);
    }

    if (transactionAmountRemaining.isGreaterThanZero()) {
      penaltyChargesPortion = currentInstallment.unpayPenaltyChargesComponent(transactionDate,
          transactionAmountRemaining);
      transactionAmountRemaining = transactionAmountRemaining.minus(penaltyChargesPortion);
    }

    if (transactionAmountRemaining.isGreaterThanZero()) {
      principalPortion = currentInstallment.unpayPrincipalComponent(transactionDate,
          transactionAmountRemaining);
      transactionAmountRemaining = transactionAmountRemaining.minus(principalPortion);
    }

    if (transactionAmountRemaining.isGreaterThanZero()) {
      interestPortion = currentInstallment.unpayInterestComponent(transactionDate,
          transactionAmountRemaining);
      transactionAmountRemaining = transactionAmountRemaining.minus(interestPortion);
    }

    loanTransaction.updateComponents(principalPortion, interestPortion, feeChargesPortion,
        penaltyChargesPortion);
    if (principalPortion.plus(interestPortion).plus(feeChargesPortion).plus(penaltyChargesPortion)
        .isGreaterThanZero()) {
      transactionMappings.add(
          LoanTransactionToRepaymentScheduleMapping.createFrom(loanTransaction, currentInstallment,
              principalPortion, interestPortion, feeChargesPortion, penaltyChargesPortion));
    }
    return transactionAmountRemaining;
  }

}
