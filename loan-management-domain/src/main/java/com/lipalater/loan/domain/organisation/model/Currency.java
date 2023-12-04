package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.io.Serializable;
import lombok.Data;

@Data
public class Currency extends AuditableModel implements Entity<Currency, Long>, Serializable {

  @Serial
  private static final long serialVersionUID = 5602395298657265524L;

  private Long id;

  private String code;

  private String name;

  private Integer decimalPlaces;

  private String displaySymbol;

  private String nameCode;

  private String displayLabel;

  private Boolean selected;

  @Override
  public Long id() {
    return id;
  }
}
