package com.lipalater.loan.domain.system.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.time.LocalDate;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Configuration extends BaseModel implements Entity<Configuration, Long> {

  @Serial
  private static final long serialVersionUID = -6110782904086220344L;

  private String name;

  private Boolean enabled;

  private Long value;

  private LocalDate dateValue;

  private String stringValue;

  private String description;

  private Boolean isTrapDoor;

  @Override
  public Long id() {
    return getId();
  }
}
