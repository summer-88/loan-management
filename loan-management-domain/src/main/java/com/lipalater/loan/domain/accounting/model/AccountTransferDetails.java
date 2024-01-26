package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.saving.account.entity.SavingsAccount;
import com.lipalater.loan.dto.accounting.enums.AccountTransferType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serial;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_account_transfer_details")
public class AccountTransferDetails extends AuditableEntity<AccountTransferDetails> {

  @Serial
  private static final long serialVersionUID = 7668466987354390025L;

  @ManyToOne
  @JoinColumn(name = "from_office_id", nullable = false)
  private Office fromOffice;

  @ManyToOne
  @JoinColumn(name = "from_client_id", nullable = false)
  private Customer fromClient;

  @ManyToOne
  @JoinColumn(name = "from_savings_account_id", nullable = true)
  private SavingsAccount fromSavingsAccount;

  @ManyToOne
  @JoinColumn(name = "to_office_id", nullable = false)
  private Office toOffice;

  @ManyToOne
  @JoinColumn(name = "to_client_id", nullable = false)
  private Customer toClient;

  @ManyToOne
  @JoinColumn(name = "to_savings_account_id", nullable = true)
  private SavingsAccount toSavingsAccount;

  @ManyToOne
  @JoinColumn(name = "to_loan_account_id", nullable = true)
  private Loan toLoanAccount;

  @ManyToOne
  @JoinColumn(name = "from_loan_account_id", nullable = true)
  private Loan fromLoanAccount;

  @Column(name = "transfer_type")
  @Enumerated(EnumType.STRING)
  private AccountTransferType transferType;

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "accountTransferDetails", orphanRemoval = true, fetch = FetchType.EAGER)
  private List<AccountTransferTransaction> accountTransferTransactions = new ArrayList<>();

  protected AccountTransferDetails() {
    //
  }

  private AccountTransferDetails(final Office fromOffice, final Customer fromClient,
      final SavingsAccount fromSavingsAccount,
      final Loan fromLoanAccount, final Office toOffice, final Customer toClient,
      final SavingsAccount toSavingsAccount,
      final Loan toLoanAccount, final AccountTransferType transferType) {
    this.fromOffice = fromOffice;
    this.fromClient = fromClient;
    this.fromSavingsAccount = fromSavingsAccount;
    this.fromLoanAccount = fromLoanAccount;
    this.toOffice = toOffice;
    this.toClient = toClient;
    this.toSavingsAccount = toSavingsAccount;
    this.toLoanAccount = toLoanAccount;
    this.transferType = transferType;
  }

  public static AccountTransferDetails savingsToSavingsTransfer(final Office fromOffice,
      final Customer fromClient,
      final SavingsAccount fromSavingsAccount, final Office toOffice, final Customer toClient,
      final SavingsAccount toSavingsAccount,
      AccountTransferType transferType) {

    return new AccountTransferDetails(fromOffice, fromClient, fromSavingsAccount, null, toOffice,
        toClient, toSavingsAccount, null,
        transferType);
  }

  public static AccountTransferDetails savingsToLoanTransfer(final Office fromOffice,
      final Customer fromClient,
      final SavingsAccount fromSavingsAccount, final Office toOffice, final Customer toClient,
      final Loan toLoanAccount,
      AccountTransferType transferType) {
    return new AccountTransferDetails(fromOffice, fromClient, fromSavingsAccount, null, toOffice,
        toClient, null, toLoanAccount,
        transferType);
  }

  public static AccountTransferDetails loanTosavingsTransfer(final Office fromOffice,
      final Customer fromClient, final Loan fromLoanAccount,
      final Office toOffice, final Customer toClient, final SavingsAccount toSavingsAccount,
      AccountTransferType transferType) {
    return new AccountTransferDetails(fromOffice, fromClient, null, fromLoanAccount, toOffice,
        toClient, toSavingsAccount, null,
        transferType);
  }

  public static AccountTransferDetails loanToLoanTransfer(Office fromOffice, Customer fromClient,
      Loan fromLoanAccount, Office toOffice,
      Customer toClient, Loan toLoanAccount, AccountTransferType transferType) {
    return new AccountTransferDetails(fromOffice, fromClient, null, fromLoanAccount, toOffice,
        toClient, null, toLoanAccount,
        transferType);
  }

  public SavingsAccount toSavingsAccount() {
    return this.toSavingsAccount;
  }

  public SavingsAccount fromSavingsAccount() {
    return this.fromSavingsAccount;
  }

  public void addAccountTransferTransaction(AccountTransferTransaction accountTransferTransaction) {
    this.accountTransferTransactions.add(accountTransferTransaction);
  }

  public Loan toLoanAccount() {
    return this.toLoanAccount;
  }

  public Loan fromLoanAccount() {
    return this.fromLoanAccount;
  }

  public AccountTransferType transferType() {
    return transferType;
  }
}
