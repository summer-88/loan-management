package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "m_loan_collateral_management")
public class LoanCollateralManagementEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 8204034513972927614L;

  @Column(name = "quantity", nullable = false, scale = 5, precision = 20)
  private BigDecimal quantity;

  @ManyToOne()
  @JoinColumn(name = "transaction_id")
  private LoanTransactionEntity loanTransaction;

  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_id", referencedColumnName = "id", nullable = false)
  private LoanEntity loan;

  @Column(name = "is_released", nullable = false)
  private boolean isReleased = false;

  @ManyToOne(optional = false)
  @JoinColumn(name = "client_collateral_id", nullable = false)
  private ClientCollateralManagementEntity clientCollateralManagement;
}
