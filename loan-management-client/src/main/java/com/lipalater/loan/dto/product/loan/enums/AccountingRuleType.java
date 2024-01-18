package com.lipalater.loan.dto.product.loan.enums;

import lombok.Getter;

@Getter
public enum AccountingRuleType {

  NONE(1, "accountingRuleType.none"), //
  CASH_BASED(2, "accountingRuleType.cash"), //
  ACCRUAL_PERIODIC(3, "accountingRuleType.accrual.periodic"), //
  ACCRUAL_UPFRONT(4, "accountingRuleType.accrual.upfront"); //

  private final Integer value;
  private final String code;

  AccountingRuleType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static AccountingRuleType fromInt(final Integer ruleTypeValue) {
    return switch (ruleTypeValue) {
      case 1 -> NONE;
      case 2 -> CASH_BASED;
      case 3 -> ACCRUAL_PERIODIC;
      case 4 -> ACCRUAL_UPFRONT;
      default -> throw new IllegalArgumentException("Unknown AccountingRuleType: " + ruleTypeValue);
    };
  }

}
