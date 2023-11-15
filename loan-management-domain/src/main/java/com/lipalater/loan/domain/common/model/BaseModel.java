package com.lipalater.loan.domain.common.model;

import lombok.Data;

@Data
public class BaseModel extends BaseTimeModel{

    private Integer createdBy;

    private Integer updatedBy;
}
