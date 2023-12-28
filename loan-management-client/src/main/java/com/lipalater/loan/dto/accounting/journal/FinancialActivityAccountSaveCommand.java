package com.lipalater.loan.dto.accounting.journal;

import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.Update;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FinancialActivityAccountSaveCommand extends Command {

  @NotNull(groups = Update.class)
  private Long id;

  @NotNull
  private Long glAccountId;

  @NotNull
  private FinancialActivityType financialActivityType;
}
