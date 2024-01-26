package com.lipalater.loan.dto.saving.enums;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

/**
 * People typically use either of the following settings when calculating there interest using the
 * daily method:
 * <ul>
 * <li>360 and</li>
 * <li>365</li>
 * </ul>
 */
@Getter
public enum SavingsInterestCalculationDaysInYearType {

  INVALID(0, "savingsInterestCalculationDaysInYearType.invalid"), //
  DAYS_360(360, "savingsInterestCalculationDaysInYearType.days360"), //
  DAYS_365(365, "savingsInterestCalculationDaysInYearType.days365");

  private final Integer value;
  private final String code;

  SavingsInterestCalculationDaysInYearType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static Object[] integerValues() {
    final List<Integer> values = new ArrayList<>();
    for (final SavingsInterestCalculationDaysInYearType enumType : values()) {
      if (enumType.getValue() > 0) {
        values.add(enumType.getValue());
      }
    }

    return values.toArray();
  }

  public static SavingsInterestCalculationDaysInYearType fromInt(final Integer type) {
    return switch (type) {
      case 360 -> DAYS_360;
      case 365 -> DAYS_365;
      default -> INVALID;
    };
  }

}
