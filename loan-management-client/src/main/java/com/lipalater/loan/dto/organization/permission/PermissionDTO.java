package com.lipalater.loan.dto.organization.permission;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import lombok.Data;

@Data
public class PermissionDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = -3559854639294070326L;

    private Integer id;

    private Integer parentId;

    private String code;

    private String name;

    private String type;

    private String url;

    private Integer sort;

    private Integer level;

    private List<PermissionDTO> children;
}
