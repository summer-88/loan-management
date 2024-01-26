package com.lipalater.loan.dto.saving.enums;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

/**
 * There are two methods to calculate the interest on a savings account:
 * <ul>
 * <li>The daily balance method; and</li>
 * <li>The average daily balance method.</li>
 * </ul>
 *
 * <p>
 * The interest calculation must be based on a point in time for determining the balance in the account, such as:
 * </p>
 * <ul>
 * <li>beginning-of-day balance</li>
 * <li>end-of-day balance</li>
 * <li>close-of-business-day balance</li>
 * </ul>
 *
 * <p>
 * Any one of the three may be used, but must be applied consistently. End-of-day balance is used by default at present.
 * </p>
 */
@Getter
public enum SavingsInterestCalculationType {

  INVALID(0, "savingsInterestCalculationType.invalid"), //
  DAILY_BALANCE(1, "savingsInterestCalculationType.dailybalance"), //
  AVERAGE_DAILY_BALANCE(2, "savingsInterestCalculationType.averagedailybalance");

  private final Integer value;
  private final String code;

  SavingsInterestCalculationType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static Object[] integerValues() {
    final List<Integer> values = new ArrayList<>();
    for (final SavingsInterestCalculationType enumType : values()) {
      if (enumType.getValue() > 0) {
        values.add(enumType.getValue());
      }
    }

    return values.toArray();
  }

  public static SavingsInterestCalculationType fromInt(final Integer type) {
    return switch (type) {
      case 1 -> SavingsInterestCalculationType.DAILY_BALANCE;
      case 2 -> SavingsInterestCalculationType.AVERAGE_DAILY_BALANCE;
      default -> SavingsInterestCalculationType.INVALID;
    };
  }

}
