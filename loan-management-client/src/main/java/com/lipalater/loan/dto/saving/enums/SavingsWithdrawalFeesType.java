package com.lipalater.loan.dto.saving.enums;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

@Getter
public enum SavingsWithdrawalFeesType {

  INVALID(0, "savingsWithdrawalFeesType.invalid"), //
  FLAT(1, "savingsWithdrawalFeesType.flat"), //
  PERCENT_OF_AMOUNT(2, "savingsWithdrawalFeesType.percent.of.amount");

  private final Integer value;
  private final String code;

  SavingsWithdrawalFeesType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static Object[] integerValues() {
    final List<Integer> values = new ArrayList<>();
    for (final SavingsWithdrawalFeesType enumType : values()) {
      if (enumType.getValue() > 0) {
        values.add(enumType.getValue());
      }
    }

    return values.toArray();
  }

  public static SavingsWithdrawalFeesType fromInt(final Integer type) {
    return switch (type) {
      case 1 -> FLAT;
      case 2 -> PERCENT_OF_AMOUNT;
      default -> INVALID;
    };
  }

}
