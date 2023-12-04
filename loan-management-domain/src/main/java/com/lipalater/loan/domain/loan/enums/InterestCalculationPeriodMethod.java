package com.lipalater.loan.domain.loan.enums;

import lombok.Getter;

@Getter
public enum InterestCalculationPeriodMethod {

  DAILY(0, "interestCalculationPeriodType.daily"), //
  SAME_AS_REPAYMENT_PERIOD(1, "interestCalculationPeriodType.same.as.repayment.period"), //
  INVALID(2, "interestCalculationPeriodType.invalid");

  private final Integer value;
  private final String code;

  InterestCalculationPeriodMethod(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static InterestCalculationPeriodMethod fromInt(final Integer selectedMethod) {

    return switch (selectedMethod) {
      case 0 -> InterestCalculationPeriodMethod.DAILY;
      case 1 -> InterestCalculationPeriodMethod.SAME_AS_REPAYMENT_PERIOD;
      default -> InterestCalculationPeriodMethod.INVALID;
    };
  }

  public boolean isDaily() {
    return this.value.equals(InterestCalculationPeriodMethod.DAILY.getValue());
  }

}
