package com.lipalater.loan.dto.accounting.enums;

import lombok.Getter;

@Getter
public enum GLAccountUsage {

  DETAIL(1, "accountUsage.detail"),
  HEADER(2, "accountUsage.header");

  private final Integer value;
  private final String code;

  GLAccountUsage(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static GLAccountUsage fromInt(final int i) {
    return switch (i) {
      case 1 -> DETAIL;
      case 2 -> HEADER;
      default -> throw new IllegalArgumentException("Unexpected value: " + i);
    };
  }

  @Override
  public String toString() {
    return name().toString();
  }

}
