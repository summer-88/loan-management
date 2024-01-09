package com.lipalater.loan.dto.accounting.journal;

import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostSingleDebitOrCreditEntryRequest")
public class PostSingleDebitOrCreditEntryRequest {

  @NotNull
  private Long glAccountId;

  @NotNull
  private BigDecimal amount;

  private String comments;

  @Schema(hidden = true)
  private JournalEntryType journalEntryType;
}
