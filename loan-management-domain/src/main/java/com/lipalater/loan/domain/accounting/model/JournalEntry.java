package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.domain.organisation.model.Office;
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

  @Column(name = "entry_date", nullable = false)
  @NotNull
  private LocalDate transactionDate;

  @Column(name = "currency_code")
  private String currencyCode;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "reversal_id")
  private JournalEntry reversalJournalEntry;

  @Column(name = "transaction_id", nullable = false, length = 64)
  private String transactionId;

  @NotNull
  @Column(name = "reversed")
  private Boolean reversed;

  @NotNull
  @Column(name = "manual_entry")
  private Boolean manualEntry;

  @Column(name = "loan_transaction_id")
  private Boolean loanTransactionId;

  @Column(name = "savings_transaction_id")
  private Long savingsTransactionId;

  @Column(name = "client_transaction_id")
  private Long clientTransactionId;

  @Column(name = "share_transaction_id")
  private Long shareTransactionId;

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
}
