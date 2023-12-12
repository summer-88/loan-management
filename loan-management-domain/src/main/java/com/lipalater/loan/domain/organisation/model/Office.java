package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.time.LocalDate;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class Office extends AuditableModel implements Entity<Office, Long> {

  @Serial
  private static final long serialVersionUID = -1406732384782892638L;

  private String name;

  private String nameDecorated;

  private LocalDate openingDate;

  private Integer hierarchy;

  private Long parentId;

  private String parentName;

  @Override
  public Long id() {
    return getId();
  }
}
