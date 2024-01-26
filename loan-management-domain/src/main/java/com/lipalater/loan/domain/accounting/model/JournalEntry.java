package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.saving.account.entity.SavingsAccountTransaction;
import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import com.lipalater.loan.dto.accounting.enums.PortfolioProductType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "acc_gl_journal_entry")
public class JournalEntry extends AuditableEntity<JournalEntry> {

  @Serial
  private static final long serialVersionUID = -1448090408448942922L;

  @NotNull
  @ManyToOne
  @JoinColumn(name = "office_id", nullable = false)
  private Office office;

  @ManyToOne
  @JoinColumn(name = "payment_details_id", nullable = true)
  private PaymentDetail paymentDetail;

  @NotNull
  @ManyToOne
  @JoinColumn(name = "account_id", nullable = false)
  private GLAccount glAccount;

  @Column(name = "currency_code")
  private String currencyCode;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "reversal_id")
  private JournalEntry reversalJournalEntry;

  @Column(name = "transaction_id", nullable = false, length = 64)
  private String transactionId;

  @ManyToOne
  @JoinColumn(name = "loan_transaction_id", nullable = false)
  private LoanTransaction loanTransaction;

  @ManyToOne
  @JoinColumn(name = "savings_transaction_id", nullable = false)
  private SavingsAccountTransaction savingsTransaction;

  @Column(name = "client_transaction_id")
  private Long clientTransaction;

  @Column(name = "share_transaction_id")
  private Long shareTransactionId;

  @NotNull
  @Column(name = "reversed")
  private Boolean reversed;

  @NotNull
  @Column(name = "manual_entry")
  private Boolean manualEntry;

  @Column(name = "entry_date", nullable = false)
  @NotNull
  private LocalDate transactionDate;

  @NotNull
  @Enumerated(EnumType.STRING)
  @Column(name = "journal_entry_type", length = 32)
  private JournalEntryType journalEntryType;

  @NotNull
  @Column(name = "amount", precision = 16, scale = 6)
  private BigDecimal amount;

  @Column(name = "description", length = 512)
  private String comments;

  @Enumerated(EnumType.STRING)
  @Column(name = "entity_type", length = 32)
  private PortfolioProductType entityType;

  @Column(name = "entity_id")
  private Long entityId;

  @Column(name = "ref_num", length = 512)
  private String referenceNumber;

  public JournalEntry() {
    //
  }

  public static JournalEntry createNew(final Office office, final PaymentDetail paymentDetail,
      final GLAccount glAccount,
      final String currencyCode, final String transactionId, final boolean manualEntry,
      final LocalDate transactionDate,
      final JournalEntryType journalEntryType, final BigDecimal amount, final String description,
      final PortfolioProductType entityType,
      final Long entityId, final String referenceNumber, final LoanTransaction loanTransaction,
      final SavingsAccountTransaction savingsTransaction, final Long clientTransaction,
      Long shareTransactionId) {
    return new JournalEntry(office, paymentDetail, glAccount, currencyCode, transactionId,
        manualEntry, transactionDate,
        journalEntryType, amount, description, entityType, entityId, referenceNumber,
        loanTransaction,
        savingsTransaction, clientTransaction, shareTransactionId);
  }

  public JournalEntry(final Office office, final PaymentDetail paymentDetail,
      final GLAccount glAccount, final String currencyCode,
      final String transactionId, final boolean manualEntry, final LocalDate transactionDate,
      final JournalEntryType type,
      final BigDecimal amount, final String description, final PortfolioProductType entityType,
      final Long entityId, final String referenceNumber,
      final LoanTransaction loanTransaction, final SavingsAccountTransaction savingsTransaction,
      final Long clientTransaction, final Long shareTransactionId) {
    this.office = office;
    this.glAccount = glAccount;
    this.reversalJournalEntry = null;
    this.transactionId = transactionId;
    this.reversed = false;
    this.manualEntry = manualEntry;
    this.transactionDate = transactionDate;
    this.journalEntryType = type;
    this.amount = amount;
    this.comments = StringUtils.defaultIfEmpty(description, null);
    this.entityType = entityType;
    this.entityId = entityId;
    this.referenceNumber = referenceNumber;
    this.currencyCode = currencyCode;
    this.loanTransaction = loanTransaction;
    this.savingsTransaction = savingsTransaction;
    this.clientTransaction = clientTransaction;
    this.paymentDetail = paymentDetail;
    this.shareTransactionId = shareTransactionId;
  }


  public boolean isDebitEntry() {
    return JournalEntryType.DEBIT.equals(this.journalEntryType);
  }

}
