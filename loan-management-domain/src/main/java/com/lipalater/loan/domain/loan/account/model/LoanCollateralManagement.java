package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.collateral.model.ClientCollateralManagement;
import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.loan.account.data.LoanCollateralManagementData;
import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_loan_collateral_management")
public class LoanCollateralManagement extends BaseEntity<LoanCollateralManagement> {

  @Serial
  private static final long serialVersionUID = -3188697109546578481L;

  @Column(name = "quantity", nullable = false, scale = 5, precision = 20)
  private BigDecimal quantity;

  @ManyToOne()
  @JoinColumn(name = "transaction_id")
  private LoanTransaction loanTransaction = null;

  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_id", referencedColumnName = "id", nullable = false)
  private Loan loan;

  @Column(name = "is_released", nullable = false)
  private boolean isReleased = false;

  @ManyToOne(optional = false)
  @JoinColumn(name = "client_collateral_id", nullable = false)
  private ClientCollateralManagement clientCollateralManagement;

  public LoanCollateralManagement() {

  }

  public LoanCollateralManagement(final BigDecimal quantity, final boolean isReleased) {
    this.quantity = quantity;
    this.isReleased = isReleased;
  }

  private LoanCollateralManagement(final BigDecimal quantity,
      final ClientCollateralManagement clientCollateralManagement) {
    this.clientCollateralManagement = clientCollateralManagement;
    this.quantity = quantity;
  }

  public static LoanCollateralManagement from(
      final ClientCollateralManagement clientCollateralManagement, final BigDecimal quantity) {
    return new LoanCollateralManagement(quantity, clientCollateralManagement);
  }

  public static LoanCollateralManagement fromExisting(
      final ClientCollateralManagement clientCollateralManagement,
      final BigDecimal quantity, final Loan loan, final LoanTransaction transaction,
      final Long id) {
    LoanCollateralManagement loanCollateralManagementInstance = new LoanCollateralManagement(
        quantity, clientCollateralManagement);
    loanCollateralManagementInstance.setLoan(loan);
    loanCollateralManagementInstance.setLoanTransactionData(transaction);
    loanCollateralManagementInstance.setId(id);
    return loanCollateralManagementInstance;
  }

  public void setLoanTransactionData(final LoanTransaction loanTransaction) {
    this.loanTransaction = loanTransaction;
  }


  public Loan getLoanData() {
    return this.loan;
  }


  public boolean isReleased() {
    return this.isReleased;
  }

  public LoanCollateralManagementData toCommand() {
    return new LoanCollateralManagementData(this.clientCollateralManagement.getId(),
        this.getQuantity(), null, null, getId());
  }
}
