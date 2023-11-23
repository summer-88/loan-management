package com.lipalater.loan.dto.organization.role;

import com.lipalater.loan.dto.organization.permission.PermissionWithoutChildrenDTO;
import java.util.List;
import lombok.Data;

@Data
public class RoleDetailDTO extends RoleDTO {
    private List<PermissionWithoutChildrenDTO> permissions;
}
