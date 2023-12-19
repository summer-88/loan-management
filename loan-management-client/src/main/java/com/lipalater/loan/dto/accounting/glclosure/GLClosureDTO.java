package com.lipalater.loan.dto.accounting.glclosure;

import com.lipalater.loan.dto.shared.DTO;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GLClosureDTO extends DTO {

  private Long officeId;

  private String officeName;

  private Boolean deleted;

  private LocalDate closingDate;

  private String comments;
}
