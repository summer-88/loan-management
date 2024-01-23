package com.lipalater.loan.dto.product.loan.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum LoanProductValueConditionType {

  INVALID(0, "LoanProductValueConditionType.invalid"), //
  LESS_THAN(1, "LoanProductValueConditionType.lessThan"),//
  EQUAL(2, "LoanProductValueConditionType.equal"), //
  GREATER_THAN(3, "LoanProductValueConditionType.greaterThan"); //

  private final Integer value;
  private final String code;

  public static LoanProductValueConditionType fromInt(final Integer type) {
    return switch (type) {
      case 1 -> LESS_THAN;
      case 2 -> EQUAL;
      case 3 -> GREATER_THAN;
      default -> INVALID;
    };
  }

  public boolean isValueConditionTypeEqual() {
    return LoanProductValueConditionType.EQUAL.equals(this);
  }

  public boolean isValueConditionTypeGreaterThan() {
    return LoanProductValueConditionType.GREATER_THAN.equals(this);
  }

}
