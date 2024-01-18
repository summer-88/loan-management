package com.lipalater.loan.dto.loan.account;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WithdrawnByApplicantLoanRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = -4546047130477772399L;

  @NotNull
  @Schema(example = "2024-01-01")
  private LocalDate withdrawnOnDate;

  @Size(max = 255)
  private String note;
}
