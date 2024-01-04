package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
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
@Table(name = "m_loan_topup")
public class LoanTopupDetailsEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 289568982800539679L;
  @OneToOne
  @JoinColumn(name = "loan_id", nullable = false)
  private LoanEntity loan;

  @Column(name = "closure_loan_id", nullable = false)
  private Long closureLoanId;

  @Column(name = "account_transfer_details_id", nullable = true)
  private Long accountTransferDetailsId;

  @Column(name = "topup_amount", nullable = true)
  private BigDecimal topupAmount;
}
