package com.lipalater.loan.dto.product.loan.data;

import com.lipalater.loan.dto.product.loan.enums.LoanProductParamType;
import com.lipalater.loan.dto.product.loan.enums.LoanProductValueConditionType;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoanProductBorrowerCycleVariationData implements Serializable {

  @Serial
  private static final long serialVersionUID = -1495702042098418615L;

  private final Long id;

  private final Integer borrowerCycleNumber;

  private final LoanProductParamType paramType;

  private final LoanProductValueConditionType valueConditionType;

  private final BigDecimal minValue;

  private final BigDecimal maxValue;

  private final BigDecimal defaultValue;
}
