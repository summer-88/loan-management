package com.lipalater.loan.dto.loan.product.enums;

import lombok.Getter;

@Getter
public enum ChargePaymentMode {

  REGULAR(0, "chargepaymentmode.regular"), //
  ACCOUNT_TRANSFER(1, "chargepaymentmode.accounttransfer");

  private final Integer value;
  private final String code;

  ChargePaymentMode(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static Object[] validValues() {
    return new Integer[]{ChargePaymentMode.REGULAR.getValue(),
        ChargePaymentMode.ACCOUNT_TRANSFER.getValue()};
  }

  public static ChargePaymentMode fromInt(final Integer paymentMode) {
    return switch (paymentMode) {
      case 1 -> ACCOUNT_TRANSFER;
      default -> REGULAR;
    };
  }

  public boolean isPaymentModeAccountTransfer() {
    return this.value.equals(ChargePaymentMode.ACCOUNT_TRANSFER.getValue());
  }
}
