package com.lipalater.loan.dto.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class PermissionDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = -3559854639294070326L;

    private String grouping;

    private String code;

    private String entityName;

    private String actionName;

    private Boolean selected;
}
