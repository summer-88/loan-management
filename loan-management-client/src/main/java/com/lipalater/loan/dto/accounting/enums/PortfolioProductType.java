package com.lipalater.loan.dto.accounting.enums;

import lombok.Getter;

@Getter
public enum PortfolioProductType {

  LOAN(1, "productType.loan"),
  SAVING(2, "productType.saving"),
  PROVISIONING(3, "productType.provisioning"),
  SHARES(4, "productType.shares"),
  CLIENT(5, "productType.client"),
  ;

  private final Integer value;
  private final String code;

  PortfolioProductType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static PortfolioProductType fromInt(final Integer type) {
    return switch (type) {
      case 1 -> LOAN;
      case 2 -> SAVING;
      case 3 -> PROVISIONING;
      case 4 -> SHARES;
      case 5 -> CLIENT;
      default -> throw new IllegalArgumentException("Unknown PortfolioProductType: " + type);
    };
  }

  @Override
  public String toString() {
    return name().replace("_", " ");
  }

  public boolean isSavingProduct() {
    return this.value.equals(PortfolioProductType.SAVING.getValue());
  }

  public boolean isLoanProduct() {
    return this.value.equals(PortfolioProductType.LOAN.getValue());
  }

  public boolean isClient() {
    return this.value.equals(PortfolioProductType.CLIENT.getValue());
  }

  public boolean isShareProduct() {
    return this.value.equals(PortfolioProductType.SHARES.getValue());
  }

}
