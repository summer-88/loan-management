package com.lipalater.loan.dto.organization.role;

import com.lipalater.loan.dto.organization.permission.PermissionDTO;
import java.util.List;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoleDetailDTO extends RoleDTO {

  private List<PermissionDTO> permissions;
}
