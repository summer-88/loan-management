package com.lipalater.loan.dto.loan.product.enums;

import java.util.HashMap;
import java.util.Map;
import lombok.Getter;

/***
 * * People typically use either of the following settings when defining interest recalculation method:
 * <ul>
 * <li>RESCHEDULE_NEXT_REPAYMENTS</li>
 * <li>REDUCE_NUMBER_OF_INSTALLMENTS</li>
 * <li>REDUCE_EMI_AMOUNT</li>
 * </ul>
 */

@Getter
public enum LoanRescheduleStrategyMethod {

  INVALID(0, "loanRescheduleStrategyMethod.invalid"), //
  RESCHEDULE_NEXT_REPAYMENTS(1, "loanRescheduleStrategyMethod.reschedule.next.repayments"), //
  REDUCE_NUMBER_OF_INSTALLMENTS(2, "loanRescheduleStrategyMethod.reduce.number.of.installments"), //
  REDUCE_EMI_AMOUNT(3, "loanRescheduleStrategyMethod.reduce.emi.amount");

  private static final Map<Integer, LoanRescheduleStrategyMethod> intToEnumMap = new HashMap<>();

  static {
    for (final LoanRescheduleStrategyMethod type : LoanRescheduleStrategyMethod.values()) {
      intToEnumMap.put(type.value, type);
    }
  }

  private final Integer value;
  private final String code;

  LoanRescheduleStrategyMethod(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static LoanRescheduleStrategyMethod fromInt(final Integer ruleTypeValue) {
    return intToEnumMap.get(ruleTypeValue);
  }

}
