package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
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
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_loan_interest_recalculation_additional_details")
public class LoanInterestRecalculationAdditionalDetailsEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = -41728079008130732L;

  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_repayment_schedule_id", nullable = false)
  private LoanRepaymentScheduleInstallmentEntity loanRepaymentScheduleInstallment;

  @Column(name = "effective_date")
  private LocalDate effectiveDate;

  @Column(name = "amount", scale = 6, precision = 19, nullable = false)
  private BigDecimal amount;
}
