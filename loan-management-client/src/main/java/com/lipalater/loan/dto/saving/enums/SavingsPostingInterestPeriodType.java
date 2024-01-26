package com.lipalater.loan.dto.saving.enums;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

/**
 * The interest posting period is the span of time at the end of which savings earned but not yet
 * credited/posted in a client's account is credited/posted.
 */
@Getter
public enum SavingsPostingInterestPeriodType {

  INVALID(0, "savingsPostingInterestPeriodType.invalid"), //
  DAILY(1, "savingsPostingInterestPeriodType.daily"), //
  MONTHLY(4, "savingsPostingInterestPeriodType.monthly"), //
  QUATERLY(5, "savingsPostingInterestPeriodType.quarterly"), //
  BIANNUAL(6, "savingsPostingInterestPeriodType.biannual"), ANNUAL(7,
      "savingsPostingInterestPeriodType.annual");

  private final Integer value;
  private final String code;

  SavingsPostingInterestPeriodType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static Object[] integerValues() {
    final List<Integer> values = new ArrayList<>();
    for (final SavingsPostingInterestPeriodType enumType : values()) {
      if (enumType.getValue() > 0) {
        values.add(enumType.getValue());
      }
    }

    return values.toArray();
  }

  public static SavingsPostingInterestPeriodType fromInt(final Integer type) {
    return switch (type) {
      case 1 -> DAILY;
      case 4 -> MONTHLY;
      case 5 -> QUATERLY;
      case 6 -> BIANNUAL;
      case 7 -> ANNUAL;
      default -> INVALID;
    };
  }

}
