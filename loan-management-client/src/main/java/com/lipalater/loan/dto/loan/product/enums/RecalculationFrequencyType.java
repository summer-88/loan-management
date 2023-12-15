package com.lipalater.loan.dto.loan.product.enums;

import java.util.HashMap;
import java.util.Map;
import lombok.Getter;

@Getter
public enum RecalculationFrequencyType {

  INVALID(0, "interestRecalculationFrequencyType.invalid"), //
  SAME_AS_REPAYMENT_PERIOD(1, "interestRecalculationFrequencyType.same.as.repayment.period"), //
  DAILY(2, "interestRecalculationFrequencyType.daily"), //
  WEEKLY(3, "interestRecalculationFrequencyType.weekly"), //
  MONTHLY(4, "interestRecalculationFrequencyType.monthly");

  private static final Map<Integer, RecalculationFrequencyType> intToEnumMap = new HashMap<>();

  static {
    for (final RecalculationFrequencyType type : RecalculationFrequencyType.values()) {
      intToEnumMap.put(type.value, type);
    }
  }

  private final Integer value;
  private final String code;

  RecalculationFrequencyType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static RecalculationFrequencyType fromInt(final Integer ruleTypeValue) {
    if (ruleTypeValue == null) {
      return RecalculationFrequencyType.INVALID;
    }
    return intToEnumMap.get(ruleTypeValue);
  }

  public boolean isSameAsRepayment() {
    return this.value.equals(RecalculationFrequencyType.SAME_AS_REPAYMENT_PERIOD.getValue());
  }

  public boolean isDaily() {
    return this.value.equals(RecalculationFrequencyType.DAILY.getValue());
  }

  public boolean isWeekly() {
    return this.value.equals(RecalculationFrequencyType.WEEKLY.getValue());
  }

  public boolean isMonthly() {
    return this.value.equals(RecalculationFrequencyType.MONTHLY.getValue());
  }

  public boolean isSameFrequency(final PeriodFrequencyType frequencyType) {
    return switch (this) {
      case DAILY -> frequencyType.isDaily();
      case MONTHLY -> frequencyType.isMonthly();
      case WEEKLY -> frequencyType.isWeekly();
      default -> false;
    };
  }

}
