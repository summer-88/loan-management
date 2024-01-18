package com.lipalater.loan.domain.calendar.domain;

import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import lombok.Getter;
import org.springframework.util.StringUtils;

@Getter
public enum CalendarFrequencyType {

  INVALID(0, "calendarFrequencyType.invalid"),
  DAILY(1, "calendarFrequencyType.daily"),
  WEEKLY(2, "calendarFrequencyType.weekly"),
  MONTHLY(3, "calendarFrequencyType.monthly"),
  YEARLY(4, "calendarFrequencyType.yearly");

  private final Integer value;
  private final String code;

  CalendarFrequencyType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static CalendarFrequencyType fromInt(final int i) {
    return switch (i) {
      case 1 -> CalendarFrequencyType.DAILY;
      case 2 -> CalendarFrequencyType.WEEKLY;
      case 3 -> CalendarFrequencyType.MONTHLY;
      case 4 -> CalendarFrequencyType.YEARLY;
      default -> CalendarFrequencyType.INVALID;
    };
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

  /**
   * To convert from period frequency type tp calendar frequency type. This method requires code
   * refactoring.
   *
   * @param periodFrequencyType periodFrequencyType
   * @return CalendarFrequencyType
   */
  public static CalendarFrequencyType from(final PeriodFrequencyType periodFrequencyType) {
    return switch (periodFrequencyType) {
      case DAYS -> CalendarFrequencyType.DAILY;
      case WEEKS -> CalendarFrequencyType.WEEKLY;
      case MONTHS -> CalendarFrequencyType.MONTHLY;
      case YEARS -> CalendarFrequencyType.YEARLY;
      default -> CalendarFrequencyType.INVALID;
    };
  }

  /**
   * To convert from period frequency type tp calendar frequency type. This method requires code
   * refactoring.
   *
   * @param frequencyType
   * @return
   */
  public static PeriodFrequencyType from(final CalendarFrequencyType frequencyType) {
    return switch (frequencyType) {
      case DAILY -> PeriodFrequencyType.DAYS;
      case WEEKLY -> PeriodFrequencyType.WEEKS;
      case MONTHLY -> PeriodFrequencyType.MONTHS;
      case YEARLY -> PeriodFrequencyType.YEARS;
      default -> PeriodFrequencyType.INVALID;
    };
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
