package com.lipalater.loan.dto.loan.product.enums;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

/**
 *
 * People typically use either of the following settings when calculating there interest using the daily method:
 * <ul>
 * <li>Actual or</li>
 * <li>360 or</li>
 * <li>364 or</li>
 * <li>365</li>
 * </ul>
 */
@Getter
public enum DaysInYearType {

    INVALID(0, "DaysInYearType.invalid"), //
    ACTUAL(1, "DaysInYearType.actual"), //
    DAYS_360(360, "DaysInYearType.days360"), //
    DAYS_364(364, "DaysInYearType.days364"), //
    DAYS_365(365, "DaysInYearType.days365");

    private final Integer value;
    private final String code;

    DaysInYearType(final Integer value, final String code) {
        this.value = value;
        this.code = code;
    }

    public static Object[] integerValues() {
        final List<Integer> values = new ArrayList<>();
        for (final DaysInYearType enumType : values()) {
            if (enumType.getValue() > 0) {
                values.add(enumType.getValue());
            }
        }

        return values.toArray();
    }

    public static DaysInYearType fromInt(final Integer type) {
        DaysInYearType repaymentFrequencyType = DaysInYearType.INVALID;
        if (type != null) {
          repaymentFrequencyType = switch (type) {
            case 1 -> DaysInYearType.ACTUAL;
            case 360 -> DaysInYearType.DAYS_360;
            case 364 -> DaysInYearType.DAYS_364;
            case 365 -> DaysInYearType.DAYS_365;
            default -> repaymentFrequencyType;
          };
        }
        return repaymentFrequencyType;
    }

    public boolean isActual() {
        return DaysInYearType.ACTUAL.getValue().equals(this.value);
    }
}
