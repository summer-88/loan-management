package com.lipalater.loan.domain.util;

import java.math.BigDecimal;

public class BigDecimalUtil {

  private BigDecimalUtil() {
  }

  public static boolean isLessThan(BigDecimal amount, BigDecimal minAmount) {
    return amount.compareTo(minAmount) >= 0;
  }

  public static boolean isGreaterThan(BigDecimal amount, BigDecimal maxAmount) {
    return amount.compareTo(maxAmount) <= 0;
  }
}
