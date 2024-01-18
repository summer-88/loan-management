package com.lipalater.loan.dto.product.loan.enums;

import lombok.Getter;

/***
 *
 * People typically use either of the following settings when defining interest recalculation method:
 * <ul>
 * <li>NONE</li>
 * <li>INTEREST</li>
 * <li>FEE</li>
 * <li>INTEREST_AND_FEE</li>
 * </ul>
 */
@Getter
public enum InterestRecalculationCompoundingMethod {

  NONE(0, "interestRecalculationCompoundingMethod.none"), //
  INTEREST(1, "interestRecalculationCompoundingMethod.interest"), //
  FEE(2, "interestRecalculationCompoundingMethod.fee"), //
  INTEREST_AND_FEE(3, "interestRecalculationCompoundingMethod.interest.and.fee");

  private final Integer value;
  private final String code;

  InterestRecalculationCompoundingMethod(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static InterestRecalculationCompoundingMethod fromInt(final Integer value) {
    return switch (value) {
      case 0 -> NONE;
      case 1 -> INTEREST;
      case 2 -> FEE;
      case 3 -> INTEREST_AND_FEE;
      default -> throw new IllegalArgumentException("Invalid value: " + value);
    };
  }


  public boolean isFeeCompoundingEnabled() {
    return this.getValue().equals(InterestRecalculationCompoundingMethod.FEE.getValue())
        || this.getValue()
        .equals(InterestRecalculationCompoundingMethod.INTEREST_AND_FEE.getValue());
  }

  public boolean isCompoundingEnabled() {
    return !this.getValue().equals(InterestRecalculationCompoundingMethod.NONE.getValue());
  }

  public boolean isInterestCompoundingEnabled() {
    return this.getValue().equals(InterestRecalculationCompoundingMethod.INTEREST.getValue())
        || this.getValue()
        .equals(InterestRecalculationCompoundingMethod.INTEREST_AND_FEE.getValue());
  }
}
