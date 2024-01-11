package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.infrastructure.common.entity.AuditableEntity;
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
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_loan_arrears_aging", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"loan_id"}, name = "loan"),
})
public class LoanArrearsAgingEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = -8235184225339239181L;

  @OneToOne
  @JoinColumn(name = "loan_id", nullable = false)
  private LoanEntity loan;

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
