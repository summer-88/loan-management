package com.lipalater.loan.domain.loan.enums;

import lombok.Getter;

@Getter
public enum AmortizationMethod {

  EQUAL_PRINCIPAL(0, "amortizationType.equal.principal"), //
  EQUAL_INSTALLMENTS(1, "amortizationType.equal.installments"), //
  INVALID(2, "amortizationType.invalid");

  private final Integer value;
  private final String code;

  AmortizationMethod(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static AmortizationMethod fromInt(final Integer selectedMethod) {

    if (selectedMethod == null) {
      return null;
    }

    return switch (selectedMethod) {
      case 0 -> AmortizationMethod.EQUAL_PRINCIPAL;
      case 1 -> AmortizationMethod.EQUAL_INSTALLMENTS;
      default -> AmortizationMethod.INVALID;
    };
  }

  public boolean isEqualInstallment() {
    return this.value.equals(AmortizationMethod.EQUAL_INSTALLMENTS.getValue());
  }

  public boolean isEqualPrincipal() {
    return this.value.equals(AmortizationMethod.EQUAL_PRINCIPAL.getValue());
  }
}
