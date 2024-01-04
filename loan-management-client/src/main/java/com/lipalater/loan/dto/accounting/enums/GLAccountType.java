package com.lipalater.loan.dto.accounting.enums;

import lombok.Getter;

@Getter
public enum GLAccountType {

  ASSET(1, "accountType.asset"),
  LIABILITY(2, "accountType.liability"),
  EQUITY(3, "accountType.equity"),
  INCOME(4, "accountType.income"),
  EXPENSE(5, "accountType.expense"),
  ;

  private final Integer value;
  private final String code;

  GLAccountType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static GLAccountType fromInt(int id) {
    return switch (id) {
      case 1 -> ASSET;
      case 2 -> LIABILITY;
      case 3 -> EQUITY;
      case 4 -> INCOME;
      case 5 -> EXPENSE;
      default -> throw new IllegalArgumentException("Unknown GLAccountType id: " + id);
    };
  }

  public boolean isAssetType() {
    return this.value.equals(GLAccountType.ASSET.getValue());
  }

  public boolean isLiabilityType() {
    return this.value.equals(GLAccountType.LIABILITY.getValue());
  }

  public boolean isEquityType() {
    return this.value.equals(GLAccountType.EQUITY.getValue());
  }

  public boolean isIncomeType() {
    return this.value.equals(GLAccountType.INCOME.getValue());
  }

  public boolean isExpenseType() {
    return this.value.equals(GLAccountType.EXPENSE.getValue());
  }

}
