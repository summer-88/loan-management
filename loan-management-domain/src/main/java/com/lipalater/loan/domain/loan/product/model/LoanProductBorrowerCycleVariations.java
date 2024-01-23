package com.lipalater.loan.domain.loan.product.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.dto.product.loan.data.LoanProductBorrowerCycleVariationData;
import com.lipalater.loan.dto.product.loan.enums.LoanProductParamType;
import com.lipalater.loan.dto.product.loan.enums.LoanProductValueConditionType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_product_loan_variations_borrower_cycle")
public class LoanProductBorrowerCycleVariations extends
    BaseEntity<LoanProductBorrowerCycleVariations> {

  @Serial
  private static final long serialVersionUID = 3941778248690424302L;
  @ManyToOne
  @JoinColumn(name = "loan_product_id", nullable = false)
  private LoanProduct loanProduct;
  @Column(name = "borrower_cycle_number", nullable = false)
  private Integer borrowerCycleNumber;
  @Enumerated(EnumType.STRING)
  @Column(name = "param_type", nullable = false)
  private LoanProductParamType paramType;
  @Enumerated(EnumType.STRING)
  @Column(name = "value_condition", nullable = false)
  private LoanProductValueConditionType valueConditionType;
  @Column(name = "min_value", scale = 6, precision = 19)
  private BigDecimal minValue;
  @Column(name = "max_value", scale = 6, precision = 19)
  private BigDecimal maxValue;
  @Column(name = "default_value", scale = 6, precision = 19, nullable = false)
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

  public LoanProductBorrowerCycleVariationData toData() {
    return new LoanProductBorrowerCycleVariationData(getId(), this.borrowerCycleNumber,
        this.paramType,
        this.valueConditionType, this.minValue, this.maxValue, this.defaultValue);
  }

}
