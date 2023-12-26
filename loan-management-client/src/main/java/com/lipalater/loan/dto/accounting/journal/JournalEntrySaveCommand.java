package com.lipalater.loan.dto.accounting.journal;

import com.lipalater.loan.dto.shared.Command;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JournalEntrySaveCommand extends Command {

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
  private List<SingleDebitOrCreditEntrySaveCommand> credits;

  @Valid
  private List<SingleDebitOrCreditEntrySaveCommand> debits;
}
