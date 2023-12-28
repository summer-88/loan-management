package com.lipalater.loan.dto.accounting.journal;

import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import com.lipalater.loan.dto.shared.DTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FinancialActivityAccountDTO extends DTO {

  private Long glAccountId;

  private String glAccountName;

  private String glAccountCode;

  private FinancialActivityType financialActivityType;

  private GLAccountType mappedGLAccountType;
}
