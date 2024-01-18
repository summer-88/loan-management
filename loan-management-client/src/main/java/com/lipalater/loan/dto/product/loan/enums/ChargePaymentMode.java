package com.lipalater.loan.dto.product.loan.enums;

import lombok.Getter;

@Getter
public enum ChargePaymentMode {

  REGULAR(0, "chargePaymentMode.regular"), //
  ACCOUNT_TRANSFER(1, "chargePaymentMode.accountTransfer");

  private final Integer value;
  private final String code;

  ChargePaymentMode(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static ChargePaymentMode fromInt(final Integer paymentMode) {
    return switch (paymentMode) {
      case 1 -> ACCOUNT_TRANSFER;
      default -> REGULAR;
    };
  }

  public static Object[] validValues() {
    return new Integer[]{ChargePaymentMode.REGULAR.getValue(),
        ChargePaymentMode.ACCOUNT_TRANSFER.getValue()};
  }

  public boolean isPaymentModeAccountTransfer() {
    return this.value.equals(ChargePaymentMode.ACCOUNT_TRANSFER.getValue());
  }
}
