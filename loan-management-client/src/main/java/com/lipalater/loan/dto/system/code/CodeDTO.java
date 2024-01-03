package com.lipalater.loan.dto.system.code;

import com.lipalater.loan.dto.shared.DTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CodeDTO extends DTO {

  private String name;

  private Boolean systemDefined;
}
