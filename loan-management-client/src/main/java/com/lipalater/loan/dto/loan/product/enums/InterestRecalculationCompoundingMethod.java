package com.lipalater.loan.dto.loan.product.enums;

import java.util.HashMap;
import java.util.Map;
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

  private static final Map<Integer, InterestRecalculationCompoundingMethod> intToEnumMap = new HashMap<>();

  static {
    for (final InterestRecalculationCompoundingMethod type : InterestRecalculationCompoundingMethod.values()) {
      intToEnumMap.put(type.value, type);
    }
  }

  private final Integer value;
  private final String code;

  InterestRecalculationCompoundingMethod(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static InterestRecalculationCompoundingMethod fromInt(final Integer ruleTypeValue) {
    return intToEnumMap.get(ruleTypeValue);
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
