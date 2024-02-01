package com.lipalater.loan.dto.loan.account;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "LoanAccountHistoryDto")
public class LoanAccountHistoryDto implements Serializable {

  @Serial
  private static final long serialVersionUID = 7965528378587644860L;

  private BigDecimal loansTotalBalance;

  private Integer loanProductCycle;

  private BigDecimal savingsTotalBalance = BigDecimal.ZERO;

  private List<LoanAccountDto> loans = new ArrayList<>();

  private List<LoanAccountDto> savings = new ArrayList<>();
}