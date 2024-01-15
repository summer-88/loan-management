package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "m_loan_interest_recalculation_additional_details")
public class LoanInterestRecalculationAdditionalDetails extends
    BaseEntity<LoanInterestRecalculationAdditionalDetails> {

  @Serial
  private static final long serialVersionUID = 2073818821308181446L;
  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_repayment_schedule_id", nullable = false)
  private LoanRepaymentScheduleInstallment loanRepaymentScheduleInstallment;
  @Column(name = "effective_date")
  private LocalDate effectiveDate;
  @Column(name = "amount", scale = 6, precision = 19, nullable = false)
  private BigDecimal amount;

  protected LoanInterestRecalculationAdditionalDetails() {

  }

  public LoanInterestRecalculationAdditionalDetails(final LocalDate effectiveDate,
      final BigDecimal amount) {
    if (effectiveDate != null) {
      this.effectiveDate = effectiveDate;
    }
    this.amount = amount;
  }

}
