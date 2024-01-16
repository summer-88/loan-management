package com.lipalater.loan.dto.loan.account;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApproveLoanRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 6418863173523094620L;

  @DecimalMin("0")
  private BigDecimal approvedLoanAmount;

  @NotNull
  private LocalDate approvedOnDate;

  @DecimalMin("0")
  private BigDecimal netDisbursalAmount;

  @Size(max = 255)
  private String notes;

  private LocalDate expectedDisbursementDate;
}
