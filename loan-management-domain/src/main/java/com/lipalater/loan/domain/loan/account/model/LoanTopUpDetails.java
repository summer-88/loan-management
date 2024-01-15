package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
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
public class LoanTopUpDetails extends BaseEntity<LoanTopUpDetails> {

  @Serial
  private static final long serialVersionUID = 4289937778971749249L;
  @OneToOne
  @JoinColumn(name = "loan_id", nullable = false)
  private Loan loan;
  @Column(name = "closure_loan_id", nullable = false)
  private Long closureLoanId;
  @Column(name = "account_transfer_details_id", nullable = true)
  private Long accountTransferDetailsId;
  @Column(name = "topup_amount", nullable = true)
  private BigDecimal topUpAmount;

  public LoanTopUpDetails() {
  }

  public LoanTopUpDetails(final Loan loan, final Long loanIdToClose) {
    this.loan = loan;
    this.closureLoanId = loanIdToClose;
  }

  public Long getLoanIdToClose() {
    return this.closureLoanId;
  }


  public void setAccountTransferDetails(Long accountTransferDetailsId) {
    this.accountTransferDetailsId = accountTransferDetailsId;
  }

}
