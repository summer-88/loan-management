package com.lipalater.loan.dto.saving.enums;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

/**
 * An enumeration of supported calendar periods used in savings.
 */
@Getter
public enum SavingsPeriodFrequencyType {

  DAYS(0, "savingsPeriodFrequencyType.days"), //
  WEEKS(1, "savingsPeriodFrequencyType.weeks"), //
  MONTHS(2, "savingsPeriodFrequencyType.months"), //
  YEARS(3, "savingsPeriodFrequencyType.years"), //
  INVALID(4, "savingsPeriodFrequencyType.invalid");

  private final Integer value;
  private final String code;

  SavingsPeriodFrequencyType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static SavingsPeriodFrequencyType fromInt(final Integer type) {
    return switch (type) {
      case 0 -> SavingsPeriodFrequencyType.DAYS;
      case 1 -> SavingsPeriodFrequencyType.WEEKS;
      case 2 -> SavingsPeriodFrequencyType.MONTHS;
      case 3 -> SavingsPeriodFrequencyType.YEARS;
      default -> SavingsPeriodFrequencyType.INVALID;
    };
  }

  public static Object[] integerValues() {
    final List<Integer> values = new ArrayList<>();
    for (final SavingsPeriodFrequencyType enumType : values()) {
      if (!enumType.isInvalid()) {
        values.add(enumType.getValue());
      }
    }

    return values.toArray();
  }

  public boolean isInvalid() {
    return this.value.equals(SavingsPeriodFrequencyType.INVALID.value);
  }
}
