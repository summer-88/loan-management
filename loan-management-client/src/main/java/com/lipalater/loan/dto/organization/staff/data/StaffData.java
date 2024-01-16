package com.lipalater.loan.dto.organization.staff.data;

import com.lipalater.loan.dto.data.CommonStatus;
import com.lipalater.loan.dto.organization.office.data.OfficeData;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StaffData implements Serializable {

  @Serial
  private static final long serialVersionUID = 7756850014093745002L;

  private Long id;

  private String firstName;

  private String lastName;

  private String accountNbr;

  private Boolean isLoanOfficer;

  private LocalDate joiningDate;

  private CommonStatus status;

  private OfficeData office;
}
