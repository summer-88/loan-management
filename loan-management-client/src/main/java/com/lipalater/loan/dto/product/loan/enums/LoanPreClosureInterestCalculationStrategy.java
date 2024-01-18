package com.lipalater.loan.dto.product.loan.enums;

import java.util.HashMap;
import java.util.Map;
import lombok.Getter;

@Getter
public enum LoanPreClosureInterestCalculationStrategy {

  NONE(0, "loanPreClosureInterestCalculationStrategy.none"), //
  TILL_PRE_CLOSURE_DATE(1, "loanPreClosureInterestCalculationStrategy.tillPreClosureDate"), //
  TILL_REST_FREQUENCY_DATE(2, "loanPreClosureInterestCalculationStrategy.tillRestFrequencyDate");

  // REPAYMENT_PERIOD_DATE(3,
  // "loanPreClosureInterestCalculationStrategy.repaymentPeriodDate")

  private static final Map<Integer, LoanPreClosureInterestCalculationStrategy> intToEnumMap = new HashMap<>();
  @Getter
  private static int minValue;
  @Getter
  private static int maxValue;

  static {
    int i = 0;
    for (final LoanPreClosureInterestCalculationStrategy type : LoanPreClosureInterestCalculationStrategy.values()) {
      if (i == 0) {
        minValue = type.value;
      }
      intToEnumMap.put(type.value, type);
      if (minValue >= type.value) {
        minValue = type.value;
      }
      if (maxValue < type.value) {
        maxValue = type.value;
      }
      i = i + 1;
    }
  }

  private final Integer value;
  private final String code;

  LoanPreClosureInterestCalculationStrategy(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static LoanPreClosureInterestCalculationStrategy fromInt(final Integer ruleTypeValue) {
    return intToEnumMap.get(ruleTypeValue);
  }

  public boolean calculateTillRestFrequencyEnabled() {
    return this.getValue()
        .equals(LoanPreClosureInterestCalculationStrategy.TILL_REST_FREQUENCY_DATE.getValue());
  }

  public boolean calculateTillPreClosureDateEnabled() {
    return this.getValue()
        .equals(LoanPreClosureInterestCalculationStrategy.TILL_PRE_CLOSURE_DATE.getValue());
  }
}
