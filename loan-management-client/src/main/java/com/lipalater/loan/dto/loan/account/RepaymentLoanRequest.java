package com.lipalater.loan.dto.loan.account;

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
public class RepaymentLoanRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 6418863173523094620L;

  @NotNull
  private LocalDate transactionDate;

  @DecimalMin(value = "0",inclusive = false)
  @NotNull
  private BigDecimal transactionAmount;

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

  private String externalId;

  @Size(max = 255)
  private String note;

}
