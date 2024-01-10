package com.lipalater.loan.dto.organization.staff;

import com.lipalater.loan.dto.organization.office.OfficeDTO;
import com.lipalater.loan.dto.shared.DTO;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StaffDTO extends DTO {

  private String firstName;

  private String lastName;

  private String accountNbr;

  private Boolean isLoanOfficer;

  private OfficeDTO office;

  private String joiningDate;

  private String status;
}
