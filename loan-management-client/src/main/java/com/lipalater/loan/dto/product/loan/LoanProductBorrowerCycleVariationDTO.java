package com.lipalater.loan.dto.product.loan;


import com.lipalater.loan.dto.product.loan.enums.LoanProductParamType;
import com.lipalater.loan.dto.product.loan.enums.LoanProductValueConditionType;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoanProductBorrowerCycleVariationDTO implements Serializable {

  @Serial
  private static final long serialVersionUID = -102483109661860706L;

  private Integer borrowerCycleNumber;

  @Schema(hidden = true)
  private LoanProductParamType paramType;

  private LoanProductValueConditionType valueConditionType;

  private BigDecimal minValue;

  private BigDecimal maxValue;

  private BigDecimal defaultValue;
}
