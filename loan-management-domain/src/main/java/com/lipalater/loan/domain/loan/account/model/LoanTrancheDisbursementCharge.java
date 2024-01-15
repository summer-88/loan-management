package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_loan_tranche_disbursement_charge")
public class LoanTrancheDisbursementCharge extends BaseEntity<LoanTrancheDisbursementCharge> {

  @Serial
  private static final long serialVersionUID = -2648437307175948123L;

  @OneToOne
  @JoinColumn(name = "loan_charge_id", referencedColumnName = "id", nullable = false)
  private LoanCharge loanCharge;
  @ManyToOne(cascade = CascadeType.ALL, optional = false)
  @JoinColumn(name = "disbursement_detail_id", referencedColumnName = "id", nullable = false)
  private LoanDisbursementDetails loanDisbursementDetails;

  public LoanTrancheDisbursementCharge() {

  }

  public LoanTrancheDisbursementCharge(final LoanCharge loanCharge,
      final LoanDisbursementDetails loanDisbursementDetails) {
    this.loanCharge = loanCharge;
    this.loanDisbursementDetails = loanDisbursementDetails;
  }

}
