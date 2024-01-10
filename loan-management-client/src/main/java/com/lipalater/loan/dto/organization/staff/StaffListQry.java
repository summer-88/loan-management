package com.lipalater.loan.dto.organization.staff;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StaffListQry extends PageQuery {

  private String displayName;

  private Long officeId;

  private Boolean isLoanOfficer;

  private String status;
}
