package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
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
@Table(name = "m_loan_tranche_charges")
public class LoanTrancheChargeEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 3443069089430264194L;

  @ManyToOne(cascade = CascadeType.ALL, optional = false)
  @JoinColumn(name = "loan_id", nullable = false)
  private LoanEntity loan;

  @ManyToOne(cascade = CascadeType.ALL, optional = false)
  @JoinColumn(name = "charge_id", nullable = false)
  private ChargeProductEntity charge;
}
