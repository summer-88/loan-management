package com.lipalater.loan.dto.loan.product.enums;

import lombok.Getter;

@Getter
public enum RepaymentStartDateType {

  INVALID(0, "repaymentStartDateType.invalid"), //
  DISBURSEMENT_DATE(1, "repaymentStartDateType.disbursementDate"), //
  SUBMITTED_ON_DATE(2, "repaymentStartDateType.submittedOnDate");

  private final Integer value;
  private final String code;

  RepaymentStartDateType(Integer value, String code) {
    this.value = value;
    this.code = code;
  }

  public static RepaymentStartDateType fromInt(final Integer repaymentStartDateType) {
    if (repaymentStartDateType == null) {
      return RepaymentStartDateType.DISBURSEMENT_DATE;
    }
    return switch (repaymentStartDateType) {
      case 1 -> RepaymentStartDateType.DISBURSEMENT_DATE;
      case 2 -> RepaymentStartDateType.SUBMITTED_ON_DATE;
      default -> RepaymentStartDateType.INVALID;
    };
  }

  public boolean isDisbursementDate() {
    return RepaymentStartDateType.DISBURSEMENT_DATE.equals(this);
  }

  public boolean isSubmittedOnDate() {
    return RepaymentStartDateType.SUBMITTED_ON_DATE.equals(this);
  }

}
