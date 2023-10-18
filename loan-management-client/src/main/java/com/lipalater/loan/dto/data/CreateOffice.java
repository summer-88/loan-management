package com.lipalater.loan.dto.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

@Data
public class CreateOffice implements Serializable {
    @Serial
    private static final long serialVersionUID = 8112993032707305441L;

    private String name;

    private String nameDecorated;

    private LocalDate openingDate;

    private String externalId;

    private Integer parentId;
}
