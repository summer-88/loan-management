package com.lipalater.loan.dto.loan.account;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DisburseLoanRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = -741881644986622835L;

  @NotNull
  @Schema(example = "2024-01-01")
  private LocalDate actualDisbursementDate;

  private BigDecimal transactionAmount;

  private Long paymentTypeId;

  private String notes;
}
