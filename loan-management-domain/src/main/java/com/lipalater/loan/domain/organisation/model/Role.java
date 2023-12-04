package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.enums.CommonStatus;
import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import lombok.Data;

@Data
public class Role extends AuditableModel implements Entity<Role, Long>, Serializable {

  @Serial
  private static final long serialVersionUID = 3058250821611008858L;

  private Long id;

  private String name;

  private String description;

  private CommonStatus status = CommonStatus.ACTIVE;

  private List<Permission> permissions;

  @Override
  public Long id() {
    return id;
  }
}
