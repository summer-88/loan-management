package com.lipalater.loan.infrastructure.accounting.entity;

import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.GLAccountUsage;
import com.lipalater.loan.infrastructure.common.entity.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.util.List;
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
@Table(name = "acc_general_ledger_account")
public class GLAccountEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = -8523775344485647961L;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "parent_id")
  @ToString.Exclude
  private GLAccountEntity parent;

  @Size(max = 255)
  @Column(name = "name")
  @NotBlank
  private String name;

  @Size(max = 255)
  @Column(name = "name_decorated")
  private String nameDecorated;

  @Size(max = 255)
  @Column(name = "gl_code")
  @NotBlank
  private String glCode;

  @Column(name = "disabled")
  @NotNull
  private Boolean disabled;

  @Column(name = "manual_entries_allowed")
  @NotNull
  private Boolean manualEntriesAllowed;

  @Column(name = "tag_id")
  private Long tagId;

  @Column(name = "account_type")
  @Enumerated(EnumType.STRING)
  @NotNull
  private GLAccountType type;

  @Column(name = "account_usage")
  @Enumerated(EnumType.STRING)
  @NotNull
  private GLAccountUsage usage;

  @Size(max = 255)
  @Column(name = "description")
  private String description;

  @Column(name = "reconciliation_enabled")
  @NotNull
  private Boolean reconciliationEnabled;

  @Size(max = 255)
  @Column(name = "external_id")
  private String externalId;

  @OneToMany(fetch = FetchType.LAZY)
  @JoinColumn(name = "parent_id")
  private List<GLAccountEntity> children;
}