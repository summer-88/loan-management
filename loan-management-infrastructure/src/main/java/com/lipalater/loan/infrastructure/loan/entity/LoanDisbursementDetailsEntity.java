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
@Table(name = "m_loan_disbursement_detail")
public class LoanDisbursementDetailsEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 2860814710751509606L;

  @ManyToOne
  @JoinColumn(name = "loan_id", nullable = false)
  private LoanEntity loan;

  @Column(name = "expected_disburse_date")
  private LocalDate expectedDisbursementDate;

  @Column(name = "disbursedon_date")
  private LocalDate actualDisbursementDate;

  @Column(name = "principal", scale = 6, precision = 19, nullable = false)
  private BigDecimal principal;

  @Column(name = "net_disbursal_amount", scale = 6, precision = 19)
  private BigDecimal netDisbursalAmount;
}
