package com.lipalater.loan.dto.product.loan.enums;

import lombok.Getter;

@Getter
public enum AmortizationType {

  EQUAL_PRINCIPAL(0, "amortizationType.equal.principal"), //
  EQUAL_INSTALLMENTS(1, "amortizationType.equal.installments"), //
  INVALID(2, "amortizationType.invalid");

  private final Integer value;
  private final String code;

  AmortizationType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static AmortizationType fromInt(final Integer selectedType) {

    if (selectedType == null) {
      return null;
    }

    return switch (selectedType) {
      case 0 -> AmortizationType.EQUAL_PRINCIPAL;
      case 1 -> AmortizationType.EQUAL_INSTALLMENTS;
      default -> AmortizationType.INVALID;
    };
  }

  public boolean isEqualInstallment() {
    return this.value.equals(AmortizationType.EQUAL_INSTALLMENTS.getValue());
  }

  public boolean isEqualPrincipal() {
    return this.value.equals(AmortizationType.EQUAL_PRINCIPAL.getValue());
  }
}
