package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.Data;

@Data
public class Office extends AuditableModel implements Entity<Office, Long>, Serializable {

  @Serial
  private static final long serialVersionUID = -1406732384782892638L;

  private Long id;

  private String name;

  private String nameDecorated;

  private LocalDate openingDate;

  private Integer hierarchy;

  private Long parentId;

  private String parentName;

  @Override
  public Long id() {
    return id;
  }
}
