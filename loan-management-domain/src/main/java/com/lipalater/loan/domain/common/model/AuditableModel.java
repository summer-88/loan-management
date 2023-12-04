package com.lipalater.loan.domain.common.model;

import java.time.Instant;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@EqualsAndHashCode(callSuper = true)
public class AuditableModel extends BaseModel {

  private Long createdBy;

  private Instant createdAt;

  private Long updatedBy;

  private Instant updatedAt;

}
