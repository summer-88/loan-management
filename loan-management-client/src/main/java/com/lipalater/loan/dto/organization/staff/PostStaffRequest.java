package com.lipalater.loan.dto.organization.staff;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostStaffRequest")
public class PostStaffRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 4069979375946004881L;

  @NotNull
  private Long officeId;

  @NotBlank
  private String firstName;

  @NotBlank
  private String lastName;

  private String joiningDate;

  private String accountNbr;

  @NotNull
  private Boolean isLoanOfficer;
}
