package com.lipalater.loan.domain.loan.product.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.dto.loan.product.enums.LoanProductParamType;
import com.lipalater.loan.dto.loan.product.enums.LoanProductValueConditionType;
import java.io.Serial;
import java.math.BigDecimal;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class LoanProductBorrowerCycleVariations extends BaseModel {

  @Serial
  private static final long serialVersionUID = 3941778248690424302L;

  private LoanProduct loanProduct;

  private Integer borrowerCycleNumber;

  private LoanProductParamType paramType;

  private LoanProductValueConditionType valueConditionType;

  private BigDecimal minValue;

  private BigDecimal maxValue;

  private BigDecimal defaultValue;

  public LoanProductBorrowerCycleVariations(final Integer borrowerCycleNumber,
      final LoanProductParamType paramType, final LoanProductValueConditionType valueConditionType,
      final BigDecimal minValue, final BigDecimal maxValue, final BigDecimal defaultValue) {
    this.borrowerCycleNumber = borrowerCycleNumber;
    this.paramType = paramType;
    this.valueConditionType = valueConditionType;
    this.minValue = minValue;
    this.maxValue = maxValue;
    this.defaultValue = defaultValue;
  }

  public void updateLoanProduct(final LoanProduct loanProduct) {
    this.loanProduct = loanProduct;
  }

  public void copy(final LoanProductBorrowerCycleVariations borrowerCycleVariations) {
    this.defaultValue = borrowerCycleVariations.defaultValue;
    this.minValue = borrowerCycleVariations.minValue;
    this.maxValue = borrowerCycleVariations.maxValue;
    this.valueConditionType = borrowerCycleVariations.valueConditionType;
    this.borrowerCycleNumber = borrowerCycleVariations.borrowerCycleNumber;
  }

}
