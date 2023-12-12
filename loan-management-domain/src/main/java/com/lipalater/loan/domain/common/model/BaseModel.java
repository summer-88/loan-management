package com.lipalater.loan.domain.common.model;

import java.io.Serial;
import java.io.Serializable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@EqualsAndHashCode
public class BaseModel implements Serializable {

  @Serial
  private static final long serialVersionUID = -2964454331380978479L;

  private Long id;
}
