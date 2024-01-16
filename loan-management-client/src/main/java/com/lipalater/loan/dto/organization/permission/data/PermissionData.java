package com.lipalater.loan.dto.organization.permission.data;

import com.lipalater.loan.dto.organization.permission.enums.HttpType;
import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PermissionData implements Serializable {

  @Serial
  private static final long serialVersionUID = -3559854639294070326L;

  private Long id;

  private String code;

  private String name;

  private HttpType type;

  private String url;
}
