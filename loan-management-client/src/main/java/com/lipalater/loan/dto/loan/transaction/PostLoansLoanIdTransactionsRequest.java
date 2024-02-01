package com.lipalater.loan.dto.loan.transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "PostLoansLoanIdTransactionsRequest")
public class PostLoansLoanIdTransactionsRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 7698657637735027139L;
  @NotNull
  @Schema(example = "2024-01-01")
  private LocalDate transactionDate;
  @NotNull
  @DecimalMin(value = "0.0", inclusive = false)
  @Schema(example = "50000.00")
  private BigDecimal transactionAmount;
  @Size(max = 255)
  @Schema(example = "An optional note about why your adjusting or changing the transaction.")
  private String note;
  @Schema(example = "3e7791ce-aa10-11ec-b909-0242ac120002")
  private String externalId;
  @Min(1)
  @Schema(example = "3")
  private Long paymentTypeId;
  @Size(max = 50)
  private String accountNumber;
  @Size(max = 50)
  private String checkNumber;
  @Size(max = 50)
  private String routingCode;
  @Size(max = 50)
  @NotBlank
  @Schema(example = "ME123456789")
  private String receiptNumber;
  @Size(max = 50)
  private String bankNumber;
}
