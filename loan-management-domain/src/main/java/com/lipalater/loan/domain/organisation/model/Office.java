package com.lipalater.loan.domain.organisation.model;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

@Data
public class Office implements Serializable {
    @Serial
    private static final long serialVersionUID = -1406732384782892638L;

    private Integer id;

    private String name;

    private String nameDecorated;

    private LocalDate openingDate;

    private Integer parentId;

    private String parentName;
}
