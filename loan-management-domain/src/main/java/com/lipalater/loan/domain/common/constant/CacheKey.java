package com.lipalater.loan.domain.common.constant;

public class CacheKey {

  public static final String ID = "id:";

  public static final String AUTHORIZE = "authorize:";

  private CacheKey() {
    throw new IllegalStateException("Utility class");
  }
}
