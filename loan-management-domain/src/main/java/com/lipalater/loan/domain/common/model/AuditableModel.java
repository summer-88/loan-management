package com.lipalater.loan.domain.common.model;

import java.io.Serial;
import java.time.Instant;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class AuditableModel extends BaseModel {

  @Serial
  private static final long serialVersionUID = 7699357548481096018L;

  private Long createdBy;

  private Instant createdAt;

  private Long updatedBy;

  private Instant updatedAt;

}
