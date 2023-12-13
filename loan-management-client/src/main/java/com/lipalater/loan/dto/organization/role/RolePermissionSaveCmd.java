package com.lipalater.loan.dto.organization.role;

import com.lipalater.loan.dto.shared.Command;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RolePermissionSaveCmd extends Command {

  @NotNull
  private Long roleId;

  @NotBlank
  private String permissionIds;
}
