package com.lipalater.loan.dto.loan.product.enums;

public enum InterestType {
  DECLINING_BALANCE,
  FLAT;

  public enum RecalculationRestFrequencyType {
    SAME_AS_REPAYMENT_PERIOD,
    DAILY,
    WEEKLY,
    MONTHLY
  }
}
