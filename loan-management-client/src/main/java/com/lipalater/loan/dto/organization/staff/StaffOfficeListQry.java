package com.lipalater.loan.dto.organization.staff;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StaffOfficeListQry {

  private Long officeId;

  private Boolean isLoanOfficer;
}
