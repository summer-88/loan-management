package com.lipalater.loan.dto.loan.enums;


import lombok.Getter;

@Getter
public enum LoanSubStatus {

  INVALID(0, "loanSubStatusType.invalid"), //
  FORECLOSED(100, "loanSubStatusType.foreclosed");

  private final Integer value;
  private final String code;

  LoanSubStatus(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static LoanSubStatus fromInt(final Integer statusValue) {

    LoanSubStatus enumeration = LoanSubStatus.INVALID;
    switch (statusValue) {
      case 100:
        enumeration = LoanSubStatus.FORECLOSED;
        break;
    }
    return enumeration;
  }

  public boolean hasStateOf(final LoanSubStatus state) {
    return this.value.equals(state.getValue());
  }

  public boolean isForeclosed() {
    return this.value.equals(LoanSubStatus.FORECLOSED.getValue());
  }
}
