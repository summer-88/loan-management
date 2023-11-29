package com.lipalater.loan.dto.organization.staff;

import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.Update;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StaffSaveCmd extends Command {

  @NotNull(groups = Update.class)
  private Integer id;

  @NotNull
  private Integer officeId;

  @NotBlank
  private String firstName;

  @NotBlank
  private String lastName;

  private String joiningDate;

  private String accountNbr;

  @NotNull
  private Boolean isLoanOfficer;
}
