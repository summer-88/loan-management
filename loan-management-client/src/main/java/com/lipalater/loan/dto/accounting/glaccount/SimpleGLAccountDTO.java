package com.lipalater.loan.dto.accounting.glaccount;

import com.lipalater.loan.dto.shared.DTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SimpleGLAccountDTO extends DTO {

  private String name;

  private String glCode;

  private Boolean disabled;

  private Boolean manualEntriesAllowed;
}
