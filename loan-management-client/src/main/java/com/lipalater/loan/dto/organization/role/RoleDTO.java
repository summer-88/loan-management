package com.lipalater.loan.dto.organization.role;

import com.lipalater.loan.dto.shared.DTO;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoleDTO extends DTO {

  private String name;

  private String description;

  private String status;
}
