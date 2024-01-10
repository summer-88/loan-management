package com.lipalater.loan.dto.organization.permission;

import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PermissionDTO implements Serializable {

  @Serial
  private static final long serialVersionUID = -3559854639294070326L;

  private Integer id;

  private String code;

  private String name;

  private String type;

  private String url;
}
