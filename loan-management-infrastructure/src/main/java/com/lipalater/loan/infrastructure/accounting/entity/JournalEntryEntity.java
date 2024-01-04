package com.lipalater.loan.infrastructure.accounting.entity;

import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import com.lipalater.loan.dto.accounting.enums.PortfolioProductType;
import com.lipalater.loan.infrastructure.common.entity.AuditableEntity;
import com.lipalater.loan.infrastructure.organisation.entity.OfficeEntity;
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
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "acc_gl_journal_entry")
public class JournalEntryEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = -7793417087973587201L;

  @ManyToOne
  @JoinColumn(name = "office_id", nullable = false)
  @ToString.Exclude
  @NotNull
  private OfficeEntity office;

  @ManyToOne
  @JoinColumn(name = "payment_details_id", nullable = true)
  @ToString.Exclude
  private PaymentDetailEntity paymentDetail;

  @ManyToOne
  @JoinColumn(name = "account_id", nullable = false)
  @ToString.Exclude
  @NotNull
  private GLAccountEntity glAccount;

  @Column(name = "entry_date", nullable = false)
  @NotNull
  private LocalDate transactionDate;

  @Column(name = "currency_code")
  private String currencyCode;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "reversal_id")
  private JournalEntryEntity reversalJournalEntry;

  @Column(name = "transaction_id", nullable = false, length = 64)
  private String transactionId;

  @Column(name = "reversed")
  @NotNull
  private Boolean reversed;

  @Column(name = "manual_entry")
  @NotNull
  private Boolean manualEntry;

  @Column(name = "loan_transaction_id")
  private Boolean loanTransactionId;

  @Column(name = "savings_transaction_id")
  private Long savingsTransactionId;

  @Column(name = "client_transaction_id")
  private Long clientTransactionId;

  @Column(name = "share_transaction_id")
  private Long shareTransactionId;

  @Column(name = "journal_entry_type", length = 32)
  @Enumerated(EnumType.STRING)
  @NotNull
  private JournalEntryType journalEntryType;

  @Column(name = "amount", precision = 16, scale = 6)
  @NotNull
  private BigDecimal amount;

  @Column(name = "description", length = 512)
  private String comments;

  @Column(name = "entity_type", length = 32)
  @Enumerated(EnumType.STRING)
  private PortfolioProductType entityType;

  @Column(name = "entity_id")
  private Long entityId;

  @Column(name = "ref_num", length = 512)
  private String referenceNumber;
}