package com.lipalater.loan.dto.loan.product.enums;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

/**
 *
 * People typically use either of the following settings when calculating there interest using the daily method:
 * <ul>
 * <li>Actual or</li>
 * <li>30</li>
 * </ul>
 */
@Getter
public enum DaysInMonthType {

    INVALID(0, "DaysInMonthType.invalid"), //
    ACTUAL(1, "DaysInMonthType.actual"), //
    DAYS_30(30, "DaysInMonthType.days360");

    private final Integer value;
    private final String code;

    DaysInMonthType(final Integer value, final String code) {
        this.value = value;
        this.code = code;
    }

    public static Object[] integerValues() {
        final List<Integer> values = new ArrayList<>();
        for (final DaysInMonthType enumType : values()) {
            if (enumType.getValue() > 0) {
                values.add(enumType.getValue());
            }
        }

        return values.toArray();
    }

    public static DaysInMonthType fromInt(final Integer type) {
        DaysInMonthType repaymentFrequencyType = DaysInMonthType.INVALID;
        if (type != null) {
          repaymentFrequencyType = switch (type) {
            case 1 -> DaysInMonthType.ACTUAL;
            case 30 -> DaysInMonthType.DAYS_30;
            default -> repaymentFrequencyType;
          };
        }
        return repaymentFrequencyType;
    }

    public boolean isDaysInMonth_30() {
        return DaysInMonthType.DAYS_30.getValue().equals(this.value);
    }
}
