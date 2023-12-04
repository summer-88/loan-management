package com.lipalater.loan.domain.loan.enums;

import lombok.Getter;

@Getter
public enum InterestMethod {

  DECLINING_BALANCE(0, "interestType.declining.balance"),
  FLAT(1, "interestType.flat"),
  INVALID(2, "interestType.invalid");

  private final Integer value;
  private final String code;

  InterestMethod(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static InterestMethod fromInt(final Integer selectedMethod) {

    return switch (selectedMethod) {
      case 0 -> InterestMethod.DECLINING_BALANCE;
      case 1 -> InterestMethod.FLAT;
      default -> InterestMethod.INVALID;
    };
  }

  public boolean isDecliningBalance() {
    return this.value.equals(InterestMethod.DECLINING_BALANCE.getValue());
  }
}
