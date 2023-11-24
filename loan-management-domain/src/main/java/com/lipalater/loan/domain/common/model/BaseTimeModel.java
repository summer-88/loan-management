package com.lipalater.loan.domain.common.model;

import java.time.Instant;
import lombok.Data;

@Data
public class BaseTimeModel {

  private Instant createdAt;

  private Instant updatedAt;

  private Integer id;
}
