package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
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
@Table(name = "m_loan_tranche_disbursement_charge")
public class LoanTrancheDisbursementChargeEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 5880049657652672115L;

  @OneToOne
  @JoinColumn(name = "loan_charge_id", referencedColumnName = "id", nullable = false)
  private LoanChargeEntity loanCharge;

  @ManyToOne(cascade = CascadeType.ALL, optional = false)
  @JoinColumn(name = "disbursement_detail_id", referencedColumnName = "id", nullable = false)
  private LoanDisbursementDetailsEntity loanDisbursementDetails;
}
