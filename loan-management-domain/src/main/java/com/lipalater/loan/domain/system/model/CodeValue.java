package com.lipalater.loan.domain.system.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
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
public class CodeValue extends BaseModel implements Entity<CodeValue, Long> {

  @Serial
  private static final long serialVersionUID = -6110782904086220344L;

  private Long codeId;

  private String name;

  private Integer position = 0;

  private String description;

  private Boolean isActive = true;

  private Boolean isDefault = false;

  @Override
  public Long id() {
    return getId();
  }
}
