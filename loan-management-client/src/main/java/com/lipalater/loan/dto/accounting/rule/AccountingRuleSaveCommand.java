package com.lipalater.loan.dto.accounting.rule;

import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.Update;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AccountingRuleSaveCommand extends Command {

  @NotNull(groups = Update.class)
  private Long id;

  private Long officeId;

  @NotBlank
  private String name;

  private Long accountToDebit;

  private String debitTags;

  private Long accountToCredit;

  private String creditTags;

  private String description;

  private Boolean allowMultipleCredits;

  private Boolean allowMultipleDebits;
}
