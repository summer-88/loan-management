package com.lipalater.loan.dto.organization;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class RoleSaveCmd implements Serializable {

    @Serial
    private static final long serialVersionUID = -1824045347041692581L;

    private Integer id;

    private String name;

    private String status;
}
