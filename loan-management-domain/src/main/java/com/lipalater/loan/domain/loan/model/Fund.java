package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.io.Serializable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@EqualsAndHashCode(callSuper = true)
public class Fund extends BaseModel implements Entity<Fund, Long>, Serializable {

  @Serial
  private static final long serialVersionUID = 3068320174673395915L;

  private String name;

  @Override
  public Long id() {
    return getId();
  }
}
