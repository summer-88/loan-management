package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.domain.loan.model.Money;
import com.lipalater.loan.domain.saving.account.entity.SavingsAccountTransaction;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_account_transfer_transaction")
public class AccountTransferTransaction extends AuditableEntity<AccountTransferTransaction> {

  @Serial
  private static final long serialVersionUID = -703289911809781492L;

  @ManyToOne
  @JoinColumn(name = "account_transfer_details_id", nullable = true)
  private AccountTransferDetails accountTransferDetails;

  @ManyToOne
  @JoinColumn(name = "from_savings_transaction_id", nullable = true)
  private SavingsAccountTransaction fromSavingsTransaction;

  @ManyToOne
  @JoinColumn(name = "to_savings_transaction_id", nullable = true)
  private SavingsAccountTransaction toSavingsTransaction;

  @ManyToOne
  @JoinColumn(name = "to_loan_transaction_id", nullable = true)
  private LoanTransaction toLoanTransaction;

  @ManyToOne
  @JoinColumn(name = "from_loan_transaction_id", nullable = true)
  private LoanTransaction fromLoanTransaction;

  @Column(name = "is_reversed", nullable = false)
  private boolean reversed = false;

  @Column(name = "transaction_date")
  private LocalDate date;

  @Embedded
  private MonetaryCurrency currency;

  @Column(name = "amount", scale = 6, precision = 16, nullable = false)
  private BigDecimal amount;

  @Column(name = "description", length = 100)
  private String description;

  public static AccountTransferTransaction savingsToSavingsTransfer(
      final AccountTransferDetails accountTransferDetails,
      final SavingsAccountTransaction withdrawal, final SavingsAccountTransaction deposit,
      final LocalDate transactionDate,
      final Money transactionAmount, final String description) {

    return new AccountTransferTransaction(accountTransferDetails, withdrawal, deposit, null, null,
        transactionDate, transactionAmount,
        description);
  }

  public static AccountTransferTransaction savingsToLoanTransfer(
      final AccountTransferDetails accountTransferDetails,
      final SavingsAccountTransaction withdrawal, final LoanTransaction loanRepaymentTransaction,
      final LocalDate transactionDate,
      final Money transactionAmount, final String description) {
    return new AccountTransferTransaction(accountTransferDetails, withdrawal, null,
        loanRepaymentTransaction, null, transactionDate,
        transactionAmount, description);
  }

  public static AccountTransferTransaction loanTosavingsTransfer(
      final AccountTransferDetails accountTransferDetails,
      final SavingsAccountTransaction deposit, final LoanTransaction loanRefundTransaction,
      final LocalDate transactionDate,
      final Money transactionAmount, final String description) {
    return new AccountTransferTransaction(accountTransferDetails, null, deposit, null,
        loanRefundTransaction, transactionDate,
        transactionAmount, description);
  }

  protected AccountTransferTransaction() {
    //
  }

  private AccountTransferTransaction(final AccountTransferDetails accountTransferDetails,
      final SavingsAccountTransaction withdrawal,
      final SavingsAccountTransaction deposit, final LoanTransaction loanRepaymentTransaction,
      final LoanTransaction loanRefundTransaction, final LocalDate transactionDate,
      final Money transactionAmount,
      final String description) {
    this.accountTransferDetails = accountTransferDetails;
    this.fromLoanTransaction = loanRefundTransaction;
    this.fromSavingsTransaction = withdrawal;
    this.toSavingsTransaction = deposit;
    this.toLoanTransaction = loanRepaymentTransaction;
    this.date = transactionDate;
    this.currency = transactionAmount.getCurrency();
    this.amount = transactionAmount.getAmountDefaultedToNullIfZero();
    this.description = description;
  }

  public LoanTransaction getFromLoanTransaction() {
    return this.fromLoanTransaction;
  }

  public SavingsAccountTransaction getFromTransaction() {
    return this.fromSavingsTransaction;
  }

  public LoanTransaction getToLoanTransaction() {
    return this.toLoanTransaction;
  }

  public SavingsAccountTransaction getToSavingsTransaction() {
    return this.toSavingsTransaction;
  }

  public void reverse() {
    this.reversed = true;
  }

  public void updateToLoanTransaction(LoanTransaction toLoanTransaction) {
    this.toLoanTransaction = toLoanTransaction;
  }

  public AccountTransferDetails accountTransferDetails() {
    return this.accountTransferDetails;
  }

  public static AccountTransferTransaction loanToLoanTransfer(
      AccountTransferDetails accountTransferDetails,
      LoanTransaction disburseTransaction, LoanTransaction repaymentTransaction,
      LocalDate transactionDate,
      Money transactionMonetaryAmount, String description) {
    return new AccountTransferTransaction(accountTransferDetails, null, null, repaymentTransaction,
        disburseTransaction,
        transactionDate, transactionMonetaryAmount, description);
  }
}
