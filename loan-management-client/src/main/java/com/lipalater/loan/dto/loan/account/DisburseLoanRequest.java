package com.lipalater.loan.dto.loan.account;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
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
public class DisburseLoanRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = -741881644986622835L;

  @NotNull
  @Schema(example = "2024-01-01")
  private LocalDate actualDisbursementDate;

  @DecimalMin(value = "0.0", inclusive = false)
  private BigDecimal transactionAmount;

  private String externalId;

  private LocalDate adjustRepaymentDate;

  @DecimalMin(value = "0.0", inclusive = false)
  private BigDecimal fixedEmiAmount;

  private String note;

  @Min(1)
  private Long paymentTypeId;

  @Size(max = 50)
  private String accountNumber;

  @Size(max = 50)
  private String checkNumber;

  @Size(max = 50)
  private String routingCode;

  @Size(max = 50)
  private String receiptNumber;

  @Size(max = 50)
  private String bankNumber;

  @DecimalMin(value = "0.0", inclusive = false)
  private BigDecimal netDisbursalAmount;

}
