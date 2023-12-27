package com.lipalater.loan.dto.loan.product.enums;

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

  public static Object[] validValues() {
    return new Integer[]{ChargePaymentMode.REGULAR.getValue(),
        ChargePaymentMode.ACCOUNT_TRANSFER.getValue()};
  }

  public boolean isPaymentModeAccountTransfer() {
    return this.value.equals(ChargePaymentMode.ACCOUNT_TRANSFER.getValue());
  }
}
