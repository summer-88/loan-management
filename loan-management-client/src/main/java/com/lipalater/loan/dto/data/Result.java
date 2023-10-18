package com.lipalater.loan.dto.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class Result implements Serializable {
    @Serial
    private static final long serialVersionUID = 7261164167390706052L;

    private Integer resourceId;
}
