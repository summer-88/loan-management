package com.lipalater.loan.dto.accounting.journal;

import com.lipalater.loan.dto.shared.Command;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JournalEntryReversalCommand extends Command {

  @NotBlank
  private String transactionId;

  private String comments;
}
