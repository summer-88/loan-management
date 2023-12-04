package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.io.Serializable;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RolePermission implements Entity<RolePermission, Long>, Serializable {

  @Serial
  private static final long serialVersionUID = 6497761558909346969L;

  private Long id;

  private Long roleId;

  private Long permissionId;

  @Override
  public Long id() {
    return id;
  }

}
