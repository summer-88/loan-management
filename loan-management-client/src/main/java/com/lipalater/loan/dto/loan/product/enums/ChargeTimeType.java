package com.lipalater.loan.dto.loan.product.enums;

import lombok.Getter;

@Getter
public enum ChargeTimeType {

  INVALID(0, "chargeTimeType.invalid"), //
  DISBURSEMENT(1, "chargeTimeType.disbursement"), // only for loan charges
  SPECIFIED_DUE_DATE(2, "chargeTimeType.specifiedDueDate"), // for loan and loan charges
  SAVINGS_ACTIVATION(3, "chargeTimeType.savingsActivation"), // only for savings
  SAVINGS_CLOSURE(4, "chargeTimeType.savingsClosure"), // only for savings
  WITHDRAWAL_FEE(5, "chargeTimeType.withdrawalFee"), // only for savings
  ANNUAL_FEE(6, "chargeTimeType.annualFee"), // only for savings
  MONTHLY_FEE(7, "chargeTimeType.monthlyFee"), // only for savings
  INSTALMENT_FEE(8, "chargeTimeType.instalmentFee"), // only for loan charges
  OVERDUE_INSTALLMENT(9, "chargeTimeType.overdueInstallment"), // only for
  OVERDRAFT_FEE(10, "chargeTimeType.overdraftFee"), // only for savings
  WEEKLY_FEE(11, "chargeTimeType.weeklyFee"), // only for savings
  TRANCHE_DISBURSEMENT(12, "chargeTimeType.trancheDisbursement"), // only for
  // loan
  SHARE_ACCOUNT_ACTIVATION(13, "chargeTimeType.activation"), // only for loan
  SHARE_PURCHASE(14, "chargeTimeType.sharePurchase"),
  SHARE_REDEEM(15, "chargeTimeType.shareRedeem"),

  SAVINGS_NO_ACTIVITY_FEE(16, "chargeTimeType.savingsNoActivityFee"),
  DISBURSEMENT_PAID_WITH_REPAYMENT(17, "chargeTimeType.disbursementPaidWithRepayment"),
  LOAN_RESCHEDULING_FEE(18, "chargeTimeType.loanReschedulingFee"),
  OVERDUE_ON_MATURITY(19, "chargeTimeType.overdueOnMaturity"),
  LAST_INSTALLMENT_FEE(20, "chargeTimeType.lastInstallmentFee"),
  QUARTERLY_FEE(21, "chargeTimeType.quarterlyFee"),
  DISBURSEMENT_ADDED_TO_PRINCIPAL(22, "chargeTimeType.disbursementAddedToPrincipal"),
  ;

  private final Integer value;
  private final String code;

  ChargeTimeType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static Object[] validLoanValues() {
    return new Integer[]{ChargeTimeType.DISBURSEMENT.getValue(),
        ChargeTimeType.SPECIFIED_DUE_DATE.getValue(),
        ChargeTimeType.INSTALMENT_FEE.getValue(), ChargeTimeType.OVERDUE_INSTALLMENT.getValue(),
        ChargeTimeType.TRANCHE_DISBURSEMENT.getValue()};
  }

  public static Object[] validLoanChargeValues() {
    return new Integer[]{ChargeTimeType.DISBURSEMENT.getValue(),
        ChargeTimeType.SPECIFIED_DUE_DATE.getValue(),
        ChargeTimeType.INSTALMENT_FEE.getValue()};
  }

  public static Object[] validSavingsValues() {
    return new Integer[]{ChargeTimeType.SPECIFIED_DUE_DATE.getValue(),
        ChargeTimeType.SAVINGS_ACTIVATION.getValue(),
        ChargeTimeType.SAVINGS_CLOSURE.getValue(), ChargeTimeType.WITHDRAWAL_FEE.getValue(),
        ChargeTimeType.ANNUAL_FEE.getValue(),
        ChargeTimeType.MONTHLY_FEE.getValue(), ChargeTimeType.OVERDRAFT_FEE.getValue(),
        ChargeTimeType.WEEKLY_FEE.getValue(),
        ChargeTimeType.SAVINGS_NO_ACTIVITY_FEE.getValue()};
  }

  public static Object[] validClientValues() {
    return new Integer[]{ChargeTimeType.SPECIFIED_DUE_DATE.getValue()};
  }

  public static Object[] validShareValues() {
    return new Integer[]{ChargeTimeType.SHARE_ACCOUNT_ACTIVATION.getValue(),
        ChargeTimeType.SHARE_PURCHASE.getValue(),
        ChargeTimeType.SHARE_REDEEM.getValue()};
  }

  public static ChargeTimeType fromInt(final Integer chargeTime) {
    ChargeTimeType chargeTimeType = ChargeTimeType.INVALID;
    if (chargeTime != null) {
      chargeTimeType = switch (chargeTime) {
        case 1 -> DISBURSEMENT;
        case 2 -> SPECIFIED_DUE_DATE;
        case 3 -> SAVINGS_ACTIVATION;
        case 4 -> SAVINGS_CLOSURE;
        case 5 -> WITHDRAWAL_FEE;
        case 6 -> ANNUAL_FEE;
        case 7 -> MONTHLY_FEE;
        case 8 -> INSTALMENT_FEE;
        case 9 -> OVERDUE_INSTALLMENT;
        case 10 -> OVERDRAFT_FEE;
        case 11 -> WEEKLY_FEE;
        case 12 -> TRANCHE_DISBURSEMENT;
        case 13 -> SHARE_ACCOUNT_ACTIVATION;
        case 14 -> SHARE_PURCHASE;
        case 15 -> SHARE_REDEEM;
        case 16 -> SAVINGS_NO_ACTIVITY_FEE;
        case 17 -> DISBURSEMENT_PAID_WITH_REPAYMENT;
        case 18 -> LOAN_RESCHEDULING_FEE;
        case 19 -> OVERDUE_ON_MATURITY;
        case 20 -> LAST_INSTALLMENT_FEE;
        case 21 -> QUARTERLY_FEE;
        case 22 -> DISBURSEMENT_ADDED_TO_PRINCIPAL;
        default -> INVALID;
      };
    }
    return chargeTimeType;
  }

  public boolean isTimeOfDisbursement() {
    return DISBURSEMENT.equals(this);
  }

  public boolean isOnSpecifiedDueDate() {
    return SPECIFIED_DUE_DATE.equals(this);
  }

  public boolean isSavingsActivation() {
    return SAVINGS_ACTIVATION.equals(this);
  }

  public boolean isSavingsClosure() {
    return SAVINGS_CLOSURE.equals(this);
  }

  public boolean isWithdrawalFee() {
    return WITHDRAWAL_FEE.equals(this);
  }

  public boolean isSavingsNoActivityFee() {
    return SAVINGS_NO_ACTIVITY_FEE.equals(this);
  }

  public boolean isAnnualFee() {
    return ANNUAL_FEE.equals(this);
  }

  public boolean isMonthlyFee() {
    return MONTHLY_FEE.equals(this);
  }

  public boolean isWeeklyFee() {
    return WEEKLY_FEE.equals(this);
  }

  public boolean isInstalmentFee() {
    return INSTALMENT_FEE.equals(this);
  }

  public boolean isOverdueInstallment() {
    return OVERDUE_INSTALLMENT.equals(this);
  }

  public boolean isOverdraftFee() {
    return OVERDRAFT_FEE.equals(this);
  }

  public boolean isTrancheDisbursement() {
    return TRANCHE_DISBURSEMENT.equals(this);
  }

  public boolean isShareAccountActivation() {
    return SHARE_ACCOUNT_ACTIVATION.equals(this);
  }

  public boolean isSharesPurchase() {
    return SHARE_PURCHASE.equals(this);
  }

  public boolean isSharesRedeem() {
    return SHARE_REDEEM.equals(this);
  }

  public boolean isDisbursementPaidWithRepayment() {
    return DISBURSEMENT_PAID_WITH_REPAYMENT.equals(this);
  }

  public boolean isLoanReschedulingFee() {
    return LOAN_RESCHEDULING_FEE.equals(this);
  }

  public boolean isOverdueOnMaturity() {
    return OVERDUE_ON_MATURITY.equals(this);
  }

  public boolean isLastInstallmentFee() {
    return LAST_INSTALLMENT_FEE.equals(this);
  }

  public boolean isQuarterlyFee() {
    return QUARTERLY_FEE.equals(this);
  }

  public boolean isDisbursementAddedToPrincipal() {
    return DISBURSEMENT_ADDED_TO_PRINCIPAL.equals(this);
  }

  public boolean isAllowedLoanChargeTime() {
    return isTimeOfDisbursement() || isOnSpecifiedDueDate() || isInstalmentFee()
        || isOverdueInstallment() || isTrancheDisbursement();
  }

  public boolean isAllowedClientChargeTime() {
    return isOnSpecifiedDueDate();
  }

  public boolean isAllowedSavingsChargeTime() {
    return isOnSpecifiedDueDate() || isSavingsActivation() || isSavingsClosure()
        || isWithdrawalFee() || isAnnualFee() || isMonthlyFee()
        || isWeeklyFee() || isOverdraftFee() || isSavingsNoActivityFee();
  }
}
