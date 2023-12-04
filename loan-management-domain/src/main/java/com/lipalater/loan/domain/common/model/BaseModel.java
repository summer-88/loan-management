package com.lipalater.loan.domain.common.model;

import lombok.Data;

@Data
public class BaseModel extends BaseTimeModel {

  private Long createdBy;

  private Long updatedBy;
}
