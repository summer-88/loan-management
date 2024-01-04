package com.lipalater.loan.dto.system.codevalue;

import com.lipalater.loan.dto.shared.DTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CodeValueDTO extends DTO {

  private String name;

  private Integer position;

  private String description;

  private Boolean isActive;

  private Boolean isDefault;
}
