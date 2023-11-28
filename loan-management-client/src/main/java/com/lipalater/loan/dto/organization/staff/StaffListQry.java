package com.lipalater.loan.dto.organization.staff;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StaffListQry extends PageQuery {

  private String displayName;

  private Integer officeId;

  private Boolean isLoanOfficer;

  private String status;
}
