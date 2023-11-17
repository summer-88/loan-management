package com.lipalater.loan.domain.common.model;

import lombok.Data;

import java.time.Instant;

@Data
public class BaseTimeModel {

    private Instant createdAt;

    private Instant updatedAt;

    private Integer id;
}
