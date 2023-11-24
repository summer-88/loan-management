package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.io.Serializable;
import lombok.Data;

@Data
public class Permission implements Entity<Permission, Integer>, Serializable {

  @Serial
  private static final long serialVersionUID = 2924954326205558774L;

  private Integer id;

  private String code;

  private String name;

  private String type;

  private String url;

  @Override
  public Integer id() {
    return id;
  }
}
