package com.lipalater.loan.dto.loan.product;

import com.lipalater.loan.dto.shared.PageQuery;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoanListByStatusQry extends PageQuery {

  @NotBlank
  private String stateName;

  private Integer officeId;

  private Integer loanOfficerId;
}
