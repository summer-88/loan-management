package com.lipalater.loan.dto.saving.enums;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

/**
 * An enumeration of supported calendar periods used in savings.
 */
@Getter
public enum RecurringDepositType {

  INVALID(0, "recurringDepositType.invalid"),
  VOLUNTARY(1, "recurringDepositType.voluntary"), //
  MANDATORY(2, "recurringDepositType.mandatory"); //

  private final Integer value;
  private final String code;

  RecurringDepositType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static RecurringDepositType fromInt(final Integer type) {
    return switch (type) {
      case 1 -> RecurringDepositType.VOLUNTARY;
      case 2 -> RecurringDepositType.MANDATORY;
      default -> RecurringDepositType.INVALID;
    };
  }

  public static Object[] integerValues() {
    final List<Integer> values = new ArrayList<>();
    for (final RecurringDepositType enumType : values()) {
      if (enumType.getValue() > 0) {
        values.add(enumType.getValue());
      }
    }

    return values.toArray();
  }

  public boolean isInvalid() {
    return this.value.equals(RecurringDepositType.INVALID.value);
  }
}
