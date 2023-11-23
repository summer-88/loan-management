package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.organisation.enums.PermissionType;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import lombok.Data;

@Data
public class Permission implements Entity<Permission,Integer>, Serializable {

  @Serial
  private static final long serialVersionUID = 2924954326205558774L;

  private Integer id;

  private Integer parentId;

  private String code;

  private String name;

  private PermissionType type;

  private String url;

  private Integer sort;

  private Integer level;

  private List<Permission> children;

  @Override
  public Integer id() {
    return id;
  }
}
