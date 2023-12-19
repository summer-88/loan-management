package com.lipalater.loan.dto.accounting.glaccount;

import com.lipalater.loan.dto.accounting.enums.AccountType;
import com.lipalater.loan.dto.accounting.enums.AccountUsage;
import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.Update;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GLAccountSaveCommand extends Command {

  @NotNull(groups = Update.class)
  private Long id;

  private Long parentId;

  @NotBlank
  private String name;

  @NotBlank
  private String glCode;

  @NotNull
  private Boolean disabled;

  @NotNull
  private Boolean manualEntriesAllowed;

  private Long tagId;

  @NotNull
  private AccountType type;

  @NotNull
  private AccountUsage usage;

  private String description;

  @NotNull
  private Boolean reconciliationEnabled;

  private String externalId;
}
