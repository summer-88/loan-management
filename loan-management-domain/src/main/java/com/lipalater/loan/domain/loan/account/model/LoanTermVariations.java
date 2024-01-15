package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.common.model.EnumOptionData;
import com.lipalater.loan.domain.loan.account.data.LoanTermVariationsData;
import com.lipalater.loan.domain.loan.product.service.LoanEnumerations;
import com.lipalater.loan.dto.loan.enums.LoanTermVariationType;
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
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_loan_term_variations")
public class LoanTermVariations extends BaseEntity<LoanTermVariations> {

  @Serial
  private static final long serialVersionUID = -886230470320163744L;

  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_id", nullable = false)
  private Loan loan;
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
  private LoanTermVariations parent;

  public LoanTermVariations(final LoanTermVariationType termType,
      final LocalDate termApplicableFrom, final BigDecimal decimalValue,
      final LocalDate dateValue, final boolean isSpecificToInstallment, final Loan loan) {
    this.loan = loan;
    this.termApplicableFrom = termApplicableFrom;
    this.termType = termType;
    this.decimalValue = decimalValue;
    this.dateValue = dateValue;
    this.isSpecificToInstallment = isSpecificToInstallment;
    this.onLoanStatus = loan.status().getValue();
    this.isActive = true;
    this.parent = null;
  }

  public LoanTermVariations(final LoanTermVariationType termType,
      final LocalDate termApplicableFrom, final BigDecimal decimalValue,
      final LocalDate dateValue, final boolean isSpecificToInstallment, final Loan loan,
      final Integer loanStatus) {
    this.loan = loan;
    this.termApplicableFrom = termApplicableFrom;
    this.termType = termType;
    this.decimalValue = decimalValue;
    this.dateValue = dateValue;
    this.isSpecificToInstallment = isSpecificToInstallment;
    this.onLoanStatus = loanStatus;
    this.isActive = true;
    this.parent = null;
  }

  public LoanTermVariations(final LoanTermVariationType termType,
      final LocalDate termApplicableFrom, final BigDecimal decimalValue,
      final LocalDate dateValue, final boolean isSpecificToInstallment, final Loan loan,
      final Integer loanStatus,
      final Boolean isActive, final LoanTermVariations parent) {
    this.loan = loan;
    this.termApplicableFrom = termApplicableFrom;
    this.termType = termType;
    this.decimalValue = decimalValue;
    this.dateValue = dateValue;
    this.isSpecificToInstallment = isSpecificToInstallment;
    this.onLoanStatus = loanStatus;
    this.isActive = isActive;
    this.parent = parent;
  }

  public LoanTermVariations() {

  }

  public LoanTermVariationsData toData() {
    EnumOptionData type = LoanEnumerations.loanvariationType(this.termType);
    return new LoanTermVariationsData(getId(), type, this.termApplicableFrom, this.decimalValue,
        this.dateValue,
        this.isSpecificToInstallment);
  }


  public BigDecimal getTermValue() {
    return this.decimalValue;
  }


  public LocalDate fetchDateValue() {
    return this.dateValue;
  }

  public Boolean isActive() {
    return this.isActive;
  }

  public LoanTermVariations parent() {
    return this.parent;
  }

  public void updateIsActive(final Boolean isActive) {
    this.isActive = isActive;
  }

  public void markAsInactive() {
    this.isActive = false;
  }

}
