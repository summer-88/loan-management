package com.lipalater.loan.domain.loan.comp;

import java.math.MathContext;
import java.math.RoundingMode;

public class MoneyHelper {

  private static final int PRECISION = 12;
  private static RoundingMode roundingMode;
  private static MathContext mathContext;

  private MoneyHelper() {

  }

  public static RoundingMode getRoundingMode() {
    if (roundingMode == null) {
      roundingMode = RoundingMode.HALF_UP;
    }
    return roundingMode;
  }

  public static MathContext getMathContext() {
    if (mathContext == null) {
      mathContext = new MathContext(PRECISION, getRoundingMode());
    }
    return mathContext;
  }
}
