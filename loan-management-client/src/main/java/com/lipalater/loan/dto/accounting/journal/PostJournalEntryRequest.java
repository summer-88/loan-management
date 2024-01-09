package com.lipalater.loan.dto.accounting.journal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostJournalEntryRequest")
public class PostJournalEntryRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 367309857660427515L;

  @NotNull
  private Long officeId;

  private Long paymentTypeId;

  @NotBlank
  private String transactionDate;

  @NotBlank
  private String currencyCode;

  private String comments;

  private String referenceNumber;

  private Long accountingRuleId;

  private String accountNumber;

  private String checkNumber;

  private String receiptNumber;

  private String bankNumber;

  private String routingCode;

  @Schema(hidden = true)
  private String transactionId;

  @Schema(hidden = true)
  private BigDecimal amount;

  @Valid
  private List<PostSingleDebitOrCreditEntryRequest> credits;

  @Valid
  private List<PostSingleDebitOrCreditEntryRequest> debits;
}
