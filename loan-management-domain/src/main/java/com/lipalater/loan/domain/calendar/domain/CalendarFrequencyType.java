package com.lipalater.loan.domain.calendar.domain;

import com.lipalater.loan.dto.loan.product.enums.PeriodFrequencyType;
import java.util.HashMap;
import java.util.Map;
import org.springframework.util.StringUtils;

public enum CalendarFrequencyType {

  INVALID(0, "calendarFrequencyType.invalid"), DAILY(1, "calendarFrequencyType.daily"), WEEKLY(2,
      "calendarFrequencyType.weekly"), MONTHLY(3, "calendarFrequencyType.monthly"), YEARLY(4,
      "calendarFrequencyType.yearly");

  private static final Map<Integer, CalendarFrequencyType> intToEnumMap = new HashMap<>();
  private static int minValue = CalendarFrequencyType.DAILY.value;
  private static int maxValue = CalendarFrequencyType.YEARLY.value;

  static {
    for (final CalendarFrequencyType type : CalendarFrequencyType.values()) {
      intToEnumMap.put(type.value, type);
    }
  }

  private final Integer value;
  private final String code;

  CalendarFrequencyType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static CalendarFrequencyType fromInt(final int i) {
    final CalendarFrequencyType type = intToEnumMap.get(Integer.valueOf(i));
    return type;
  }

  public static CalendarFrequencyType fromString(final String frequencyString) {
    CalendarFrequencyType frequency = CalendarFrequencyType.INVALID;

    if (!StringUtils.hasText(frequencyString)) {
      return frequency;
    }

    if (frequencyString.equalsIgnoreCase(CalendarFrequencyType.DAILY.toString())) {
      frequency = CalendarFrequencyType.DAILY;
    } else if (frequencyString.equalsIgnoreCase(CalendarFrequencyType.WEEKLY.toString())) {
      frequency = CalendarFrequencyType.WEEKLY;
    } else if (frequencyString.equalsIgnoreCase(CalendarFrequencyType.MONTHLY.toString())) {
      frequency = CalendarFrequencyType.MONTHLY;
    } else if (frequencyString.equalsIgnoreCase(CalendarFrequencyType.YEARLY.toString())) {
      frequency = CalendarFrequencyType.YEARLY;
    }

    return frequency;
  }

  public static int getMinValue() {
    return minValue;
  }

  public static int getMaxValue() {
    return maxValue;
  }

  /**
   * To convert from period frequency type tp calendar frequency type. This method requires code
   * refactoring.
   *
   * @param periodFrequencyType periodFrequencyType
   * @return CalendarFrequencyType
   */
  public static CalendarFrequencyType from(final PeriodFrequencyType periodFrequencyType) {
    switch (periodFrequencyType) {
      case DAYS:
        return CalendarFrequencyType.DAILY;
      case WEEKS:
        return CalendarFrequencyType.WEEKLY;
      case MONTHS:
        return CalendarFrequencyType.MONTHLY;
      case YEARS:
        return CalendarFrequencyType.YEARLY;
      default:
        return CalendarFrequencyType.INVALID;
    }
  }

  /**
   * To convert from period frequency type tp calendar frequency type. This method requires code
   * refactoring.
   *
   * @param frequencyType
   * @return
   */
  public static PeriodFrequencyType from(final CalendarFrequencyType frequencyType) {
    switch (frequencyType) {
      case DAILY:
        return PeriodFrequencyType.DAYS;
      case WEEKLY:
        return PeriodFrequencyType.WEEKS;
      case MONTHLY:
        return PeriodFrequencyType.MONTHS;
      case YEARLY:
        return PeriodFrequencyType.YEARS;
      default:
        return PeriodFrequencyType.INVALID;
    }
  }

  public Integer getValue() {
    return this.value;
  }

  public String getCode() {
    return this.code;
  }

  @Override
  public String toString() {
    return name().toString();
  }

  public boolean isWeekly() {
    return this.value.equals(CalendarFrequencyType.WEEKLY.value);
  }

  public boolean isMonthly() {
    return this.value.equals(CalendarFrequencyType.MONTHLY.value);
  }

  public boolean isInvalid() {
    return this.value.equals(CalendarFrequencyType.INVALID.value);
  }
}
