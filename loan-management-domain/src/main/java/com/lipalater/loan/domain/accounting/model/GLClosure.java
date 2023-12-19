package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.shared.Entity;
import java.time.LocalDate;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class GLClosure extends AuditableModel implements Entity<GLClosure, Long> {

  private Long officeId;

  private String officeName;

  private Boolean deleted = false;

  private LocalDate closingDate;

  private String comments;

  @Override
  public Long id() {
    return getId();
  }
}
