package com.lipalater.loan.dto.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class LoanDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 6204453331082691169L;

    private Integer id;
}
