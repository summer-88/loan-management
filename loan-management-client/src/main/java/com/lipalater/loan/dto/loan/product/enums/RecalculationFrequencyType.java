package com.lipalater.loan.dto.loan.product.enums;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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

  @Getter
  public enum PeriodFrequencyType {

    DAYS(0, "periodFrequencyType.days"), //
    WEEKS(1, "periodFrequencyType.weeks"), //
    MONTHS(2, "periodFrequencyType.months"), //
    YEARS(3, "periodFrequencyType.years"), //
    WHOLE_TERM(4, "periodFrequencyType.whole_term"), //
    INVALID(5, "periodFrequencyType.invalid");

    private final Integer value;
    private final String code;

    PeriodFrequencyType(final Integer value, final String code) {
      this.value = value;
      this.code = code;
    }

    public static PeriodFrequencyType fromInt(final Integer frequency) {
      PeriodFrequencyType repaymentFrequencyType = PeriodFrequencyType.INVALID;
      if (frequency != null) {
        repaymentFrequencyType = switch (frequency) {
          case 0 -> PeriodFrequencyType.DAYS;
          case 1 -> PeriodFrequencyType.WEEKS;
          case 2 -> PeriodFrequencyType.MONTHS;
          case 3 -> PeriodFrequencyType.YEARS;
          case 4 -> PeriodFrequencyType.WHOLE_TERM;
          default -> repaymentFrequencyType;
        };
      }
      return repaymentFrequencyType;
    }

    public static Object[] integerValues() {
      final List<Integer> values = new ArrayList<>();
      for (final PeriodFrequencyType enumType : values()) {
        if (!enumType.isInvalid()) {
          values.add(enumType.getValue());
        }
      }

      return values.toArray();
    }

    public boolean isMonthly() {
      return this.value.equals(PeriodFrequencyType.MONTHS.getValue());
    }

    public boolean isYearly() {
      return this.value.equals(PeriodFrequencyType.YEARS.getValue());
    }

    public boolean isWeekly() {
      return this.value.equals(PeriodFrequencyType.WEEKS.getValue());
    }

    public boolean isDaily() {
      return this.value.equals(PeriodFrequencyType.DAYS.getValue());
    }

    public boolean isWholeTerm() {
      return this.value.equals(PeriodFrequencyType.WHOLE_TERM.getValue());
    }

    public boolean isInvalid() {
      return this.value.equals(PeriodFrequencyType.INVALID.getValue());
    }
  }
}
