package com.lipalater.loan.dto.product.loan.enums;

import lombok.Getter;

@Getter
public enum InterestCalculationPeriodType {

  DAILY(0, "interestCalculationPeriodType.daily"), //
  SAME_AS_REPAYMENT_PERIOD(1, "interestCalculationPeriodType.same.as.repayment.period"), //
  INVALID(2, "interestCalculationPeriodType.invalid");

  private final Integer value;
  private final String code;

  InterestCalculationPeriodType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static InterestCalculationPeriodType fromInt(final Integer selectedMethod) {

    return switch (selectedMethod) {
      case 0 -> InterestCalculationPeriodType.DAILY;
      case 1 -> InterestCalculationPeriodType.SAME_AS_REPAYMENT_PERIOD;
      default -> InterestCalculationPeriodType.INVALID;
    };
  }

  public boolean isDaily() {
    return this.value.equals(InterestCalculationPeriodType.DAILY.getValue());
  }

}
