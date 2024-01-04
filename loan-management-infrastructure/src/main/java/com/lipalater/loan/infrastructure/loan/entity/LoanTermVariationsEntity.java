package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.dto.loan.enums.LoanTermVariationType;
import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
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
@Table(name = "m_loan_term_variations")
public class LoanTermVariationsEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 2681483811015101203L;

  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_id", nullable = false)
  private LoanEntity loan;

  @Enumerated(EnumType.STRING)
  @Column(name = "term_type", nullable = false)
  private LoanTermVariationType termType;

  @Column(name = "applicable_date", nullable = false)
  private LocalDate termApplicableFrom;

  @Column(name = "decimal_value", scale = 6, precision = 19)
  private BigDecimal decimalValue;

  @Column(name = "date_value")
  private LocalDate dateValue;

  @Column(name = "is_specific_to_installment", nullable = false)
  private boolean isSpecificToInstallment;

  @Column(name = "applied_on_loan_status", nullable = false)
  private Integer onLoanStatus;

  @Column(name = "is_active", nullable = false)
  private Boolean isActive;

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "parent_id")
  private LoanTermVariationsEntity parent;
}
