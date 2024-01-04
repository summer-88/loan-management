package com.lipalater.loan.domain.system.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.util.List;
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
public class Code extends BaseModel implements Entity<Code, Long> {

  @Serial
  private static final long serialVersionUID = -9029172928504128098L;

  private String name;

  private Boolean systemDefined = false;

  private List<CodeValue> values;

  @Override
  public Long id() {
    return getId();
  }
}
