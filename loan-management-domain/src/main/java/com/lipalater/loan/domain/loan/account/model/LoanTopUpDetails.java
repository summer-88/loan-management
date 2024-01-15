package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.math.BigDecimal;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
public class LoanTopUpDetails extends BaseModel implements Entity<LoanTopUpDetails, Long> {

  @Serial
  private static final long serialVersionUID = 4289937778971749249L;

  private Loan loan;

  private Long closureLoanId;

  private Long accountTransferDetailsId;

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

  @Override
  public Long id() {
    return getId();
  }
}
