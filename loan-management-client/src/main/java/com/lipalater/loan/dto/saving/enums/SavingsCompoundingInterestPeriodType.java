package com.lipalater.loan.dto.saving.enums;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

/**
 * <p>
 * The compounding interest period is the span of time at the end of which savings in a client's
 * account earn interest.
 * </p>
 */
@Getter
public enum SavingsCompoundingInterestPeriodType {

  INVALID(0, "savingsCompoundingInterestPeriodType.invalid"), //
  DAILY(1, "savingsCompoundingInterestPeriodType.daily"), //
  // WEEKLY(2, "savingsCompoundingInterestPeriodType.weekly"), //
  // BIWEEKLY(3, "savingsCompoundingInterestPeriodType.biweekly"), //
  MONTHLY(4, "savingsCompoundingInterestPeriodType.monthly"),

  QUATERLY(5, "savingsCompoundingInterestPeriodType.quarterly"), //
  BI_ANNUAL(6, "savingsCompoundingInterestPeriodType.biannual"), //
  ANNUAL(7, "savingsCompoundingInterestPeriodType.annual"); //

  // NO_COMPOUNDING_SIMPLE_INTEREST(8,
  // "savingsCompoundingInterestPeriodType.nocompounding");

  private final Integer value;
  private final String code;

  SavingsCompoundingInterestPeriodType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static Object[] integerValues() {
    final List<Integer> values = new ArrayList<>();
    for (final SavingsCompoundingInterestPeriodType enumType : values()) {
      if (enumType.getValue() > 0) {
        values.add(enumType.getValue());
      }
    }

    return values.toArray();
  }

  public static SavingsCompoundingInterestPeriodType fromInt(final Integer type) {
    return switch (type) {
      case 1 -> SavingsCompoundingInterestPeriodType.DAILY;
      // case 2 -> SavingsCompoundingInterestPeriodType.WEEKLY;
      // case 3 -> SavingsCompoundingInterestPeriodType.BIWEEKLY;
      case 4 -> SavingsCompoundingInterestPeriodType.MONTHLY;
      case 5 -> SavingsCompoundingInterestPeriodType.QUATERLY;
      case 6 -> SavingsCompoundingInterestPeriodType.BI_ANNUAL;
      case 7 -> SavingsCompoundingInterestPeriodType.ANNUAL;
      // case 8 -> SavingsCompoundingInterestPeriodType.NO_COMPOUNDING_SIMPLE_INTEREST;
      default -> SavingsCompoundingInterestPeriodType.INVALID;
    };
  }

}
