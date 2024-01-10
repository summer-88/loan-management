package com.lipalater.loan.dto.accounting.journal;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostJournalEntryReversalRequest")
public class PostJournalEntryReversalRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = -3004426851354145173L;

  @NotBlank
  private String transactionId;

  private String comments;
}
