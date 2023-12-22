package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.dto.loan.product.enums.LoanProductParamType;
import com.lipalater.loan.dto.loan.product.enums.LoanProductValueConditionType;
import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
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
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_product_loan_variations_borrower_cycle")
public class LoanProductBorrowerCycleVariationsEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 8924398207838184639L;

  @ManyToOne
  @JoinColumn(name = "loan_product_id", nullable = false)
  private LoanProductEntity loanProduct;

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

}
