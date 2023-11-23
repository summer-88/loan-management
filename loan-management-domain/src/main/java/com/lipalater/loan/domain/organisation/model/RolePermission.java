package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.io.Serializable;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RolePermission implements Entity<RolePermission, Integer>, Serializable {

  @Serial
  private static final long serialVersionUID = 6497761558909346969L;

  private Integer id;

  private Integer roleId;

  private Integer permissionId;

  @Override
  public Integer id() {
    return id;
  }

}
