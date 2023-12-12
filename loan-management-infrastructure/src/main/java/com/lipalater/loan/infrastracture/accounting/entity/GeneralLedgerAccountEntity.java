package com.lipalater.loan.infrastracture.accounting.entity;

import com.lipalater.loan.infrastracture.common.entity.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import java.io.Serial;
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
@Table(name = "general_ledger_account")
public class GeneralLedgerAccountEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = -8523775344485647961L;

  @Column(name = "parent_id")
  private Long parentId;

  @Size(max = 255)
  @Column(name = "name")
  private String name;

  @Size(max = 255)
  @Column(name = "name_decorated")
  private String nameDecorated;

  @Size(max = 255)
  @Column(name = "gl_code")
  private String glCode;

  @Column(name = "disabled")
  private Boolean disabled;

  @Column(name = "manual_entries_allowed")
  private Boolean manualEntriesAllowed;

  @Size(max = 32)
  @Column(name = "account_type", length = 32)
  private String accountType;

  @Size(max = 32)
  @Column(name = "account_usage", length = 32)
  private String accountUsage;

  @Size(max = 255)
  @Column(name = "description")
  private String description;

  @Column(name = "reconciliation_enabled")
  private Boolean reconciliationEnabled;

  @Size(max = 255)
  @Column(name = "external_id")
  private String externalId;

}