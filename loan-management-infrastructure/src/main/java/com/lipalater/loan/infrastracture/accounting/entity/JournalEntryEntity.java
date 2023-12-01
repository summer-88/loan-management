package com.lipalater.loan.infrastracture.accounting.entity;

import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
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
@Table(name = "journal_entries")
public class JournalEntryEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = -7793417087973587201L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "office_id")
  private Integer officeId;

  @Column(name = "gl_account_id")
  private Integer glAccountId;

  @Size(max = 255)
  @Column(name = "gl_account_code")
  private String glAccountCode;

  @Size(max = 255)
  @Column(name = "gl_account_name")
  private String glAccountName;

  @Size(max = 32)
  @Column(name = "gl_account_type", length = 32)
  private String glAccountType;

  @Column(name = "transaction_date")
  private LocalDate transactionDate;

  @Size(max = 32)
  @Column(name = "journal_entry_type", length = 32)
  private String journalEntryType;

  @Column(name = "amount", precision = 16, scale = 6)
  private BigDecimal amount;

  @Size(max = 255)
  @Column(name = "currency")
  private String currency;

  @Size(max = 255)
  @Column(name = "transaction_id")
  private String transactionId;

  @Column(name = "manual_entry")
  private Boolean manualEntry;

  @Size(max = 32)
  @Column(name = "entity_type", length = 32)
  private String entityType;

  @Column(name = "entity_id")
  private Integer entityId;

  @Column(name = "created_by_user_id")
  private Integer createdByUserId;

  @Column(name = "created_date")
  private LocalDate createdDate;

  @Column(name = "reversed")
  private Boolean reversed;

  @Column(name = "is_reconciled")
  private Boolean isReconciled;

  @Column(name = "gl_closure_id")
  private Integer glClosureId;

}