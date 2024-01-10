package com.lipalater.loan.dto.organization.role;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostRolePermissionRequest")
public class PostRolePermissionRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = -2550013695890323369L;

  private String permissionIds;
}
