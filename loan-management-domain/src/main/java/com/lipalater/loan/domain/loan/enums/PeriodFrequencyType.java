package com.lipalater.loan.domain.loan.enums;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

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

    public static Object[] integerValues() {
        final List<Integer> values = new ArrayList<>();
        for (final PeriodFrequencyType enumType : values()) {
            if (!enumType.isInvalid()) {
                values.add(enumType.getValue());
            }
        }

        return values.toArray();
    }
}
