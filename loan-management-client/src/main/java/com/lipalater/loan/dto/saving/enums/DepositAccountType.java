package com.lipalater.loan.dto.saving.enums;


import lombok.Getter;

/**
 * An enumeration of different transactions that can occur on a SavingsAccount.
 */
@Getter
public enum DepositAccountType {

  INVALID(0, "depositAccountType.invalid"), //
  SAVINGS_DEPOSIT(100, "depositAccountType.savingsDeposit"), //
  FIXED_DEPOSIT(200, "depositAccountType.fixedDeposit"), //
  RECURRING_DEPOSIT(300, "depositAccountType.recurringDeposit"), //
  CURRENT_DEPOSIT(400, "depositAccountType.currentDeposit");

  private final Integer value;
  private final String code;

  DepositAccountType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static DepositAccountType fromInt(final Integer transactionType) {
    return switch (transactionType) {
      case 100 -> DepositAccountType.SAVINGS_DEPOSIT;
      case 200 -> DepositAccountType.FIXED_DEPOSIT;
      case 300 -> DepositAccountType.RECURRING_DEPOSIT;
      case 400 -> DepositAccountType.CURRENT_DEPOSIT;
      default -> DepositAccountType.INVALID;
    };
  }

  public boolean isSavingsDeposit() {
    return this.value.equals(DepositAccountType.SAVINGS_DEPOSIT.getValue());
  }

  public boolean isFixedDeposit() {
    return this.value.equals(DepositAccountType.FIXED_DEPOSIT.getValue());
  }

  public boolean isRecurringDeposit() {
    return this.value.equals(DepositAccountType.RECURRING_DEPOSIT.getValue());
  }

  public boolean isCurrentDeposit() {
    return this.value.equals(DepositAccountType.CURRENT_DEPOSIT.getValue());
  }

  public String resourceName() {
    return switch (this) {
      case FIXED_DEPOSIT -> "Fixed Deposit Account";
      case RECURRING_DEPOSIT -> "Recurring Deposit Account";
      case SAVINGS_DEPOSIT -> "Savings Account";
      default -> "INVALID";
    };
  }

  public boolean isInvalid() {
    return this.value.equals(DepositAccountType.INVALID.value);
  }
}
