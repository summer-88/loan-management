package com.lipalater.loan.domain.system.data;

import java.io.Serializable;

/**
 * Immutable data object representing a code.
 */
public final class CodeData implements Serializable {

  private final Long id;
  @SuppressWarnings("unused")
  private final String name;
  @SuppressWarnings("unused")
  private final boolean systemDefined;

  private CodeData(final Long id, final String name, final boolean systemDefined) {
    this.id = id;
    this.name = name;
    this.systemDefined = systemDefined;
  }

  public static CodeData instance(final Long id, final String name, final boolean systemDefined) {
    return new CodeData(id, name, systemDefined);
  }

  public Long getCodeId() {
    return this.id;
  }
}
