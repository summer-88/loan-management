package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.loan.account.model.Loan;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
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
@Table(name = "m_loan_arrears_aging", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"loan_id"}, name = "loan"),
})
public class LoanArrearsAging extends BaseEntity<LoanArrearsAging> {

  @Serial
  private static final long serialVersionUID = -890498596667661554L;

  @OneToOne
  @JoinColumn(name = "loan_id", nullable = false)
  private Loan loan;
  @Column(name = "principal_overdue_derived", scale = 6, precision = 16, nullable = false)
  private BigDecimal principalOverdueDerived;
  @Column(name = "interest_overdue_derived", scale = 6, precision = 16, nullable = false)
  private BigDecimal interestOverdueDerived;
  @Column(name = "fee_charges_overdue_derived", scale = 6, precision = 16, nullable = false)
  private BigDecimal feeChargesOverdueDerived;
  @Column(name = "penalty_charges_overdue_derived", scale = 6, precision = 16, nullable = false)
  private BigDecimal penaltyChargesOverdueDerived;
  @Column(name = "total_overdue_derived", scale = 6, precision = 16, nullable = false)
  private BigDecimal totalOverdueDerived;
  @Column(name = "overdue_since_date_derived")
  private LocalDate overdueSinceDateDerived;

}
