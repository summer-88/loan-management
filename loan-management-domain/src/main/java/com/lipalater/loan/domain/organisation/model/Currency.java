package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.shared.Entity;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class Currency implements Entity<Currency,Integer>, Serializable {

    @Serial
    private static final long serialVersionUID = 5602395298657265524L;

    private Integer id;

    private String code;

    private String name;

    private Integer decimalPlaces;

    private String displaySymbol;

    private String nameCode;

    private String displayLabel;

    private Boolean selected;

    @Override
    public Integer id() {
        return id;
    }
}
