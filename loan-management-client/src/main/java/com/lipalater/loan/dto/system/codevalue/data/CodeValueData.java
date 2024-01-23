package com.lipalater.loan.dto.system.codevalue.data;

import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Immutable data object represent code-value data in system.
 */
@Getter
@AllArgsConstructor
public class CodeValueData implements Serializable {

  @Serial
  private static final long serialVersionUID = 4810801124624307263L;

  private final Long id;
  private final String name;
  private final Integer position;
  private final String description;
  private final boolean active;
  private final boolean mandatory;

  public CodeValueData(final Long id) {
    this.id = id;
    this.name = null;
    this.position = null;
    this.description = null;
    this.active = false;
    this.mandatory = false;
  }

  public static CodeValueData instance(final Long id, final String name, final Integer position,
      final boolean isActive, final boolean mandatory) {
    return new CodeValueData(id, name, position, null, isActive, mandatory);
  }

  public static CodeValueData instance(final Long id, final String name, final String description,
      final boolean isActive, final boolean mandatory) {
    return new CodeValueData(id, name, null, description, isActive, mandatory);
  }

  public static CodeValueData instance(final Long id, final String name, final String description,
      final boolean isActive) {
    return new CodeValueData(id, name, null, description, isActive, false);
  }

  public static CodeValueData instance(final Long id, final String name) {
    return new CodeValueData(id, name, null, null, false, false);
  }

  public static CodeValueData instance(final Long id, final String name, final Integer position,
      final String description, final boolean isActive, final boolean mandatory) {
    return new CodeValueData(id, name, position, description, isActive, mandatory);
  }
}
