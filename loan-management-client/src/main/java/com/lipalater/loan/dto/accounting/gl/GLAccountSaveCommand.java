package com.lipalater.loan.dto.accounting.gl;

import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.Update;
import io.swagger.v3.oas.annotations.media.Schema;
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

  @NotBlank
  @Schema(allowableValues = {"Assert", "Liability", "Equity", "Income",
      "Expense"})
  private String type;

  @NotBlank
  @Schema(allowableValues = {"Detail", "Header"})
  private String usage;

  private String description;

  @NotNull
  private Boolean reconciliationEnabled;

  private String externalId;
}
