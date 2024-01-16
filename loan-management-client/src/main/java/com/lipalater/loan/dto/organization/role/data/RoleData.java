package com.lipalater.loan.dto.organization.role.data;

import com.lipalater.loan.dto.data.CommonStatus;
import com.lipalater.loan.dto.organization.permission.data.PermissionData;
import java.io.Serial;
import java.io.Serializable;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RoleData implements Serializable {

  @Serial
  private static final long serialVersionUID = 7427650667457341196L;

  private Long id;

  private String name;

  private String description;

  private CommonStatus status;

  private Set<PermissionData> permissions;
}
