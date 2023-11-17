package com.lipalater.loan.dto.organization.role;

import com.lipalater.loan.dto.shared.DTO;
import lombok.Data;

@Data
public class RoleDTO extends DTO {

    private Integer id;

    private String name;

    private String description;

    private Integer sort;

    private String status;
}
