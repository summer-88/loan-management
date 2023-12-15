package com.lipalater.loan.dto.loan.product.enums;

import lombok.Getter;

@Getter
public enum InterestType {

  DECLINING_BALANCE(0, "interestType.declining.balance"),
  FLAT(1, "interestType.flat"),
  INVALID(2, "interestType.invalid");

  private final Integer value;
  private final String code;

  InterestType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static InterestType fromInt(final Integer selectedMethod) {

    return switch (selectedMethod) {
      case 0 -> InterestType.DECLINING_BALANCE;
      case 1 -> InterestType.FLAT;
      default -> InterestType.INVALID;
    };
  }

  public boolean isDecliningBalance() {
    return this.value.equals(InterestType.DECLINING_BALANCE.getValue());
  }
}
