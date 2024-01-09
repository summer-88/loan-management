package com.lipalater.loan.dto.accounting.financial;

import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostFinancialActivityAccountRequest")
public class PutFinancialActivityAccountRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 2057840785440054981L;

  @NotNull
  private Long glAccountId;

  @NotNull
  private FinancialActivityType financialActivityType;
}
