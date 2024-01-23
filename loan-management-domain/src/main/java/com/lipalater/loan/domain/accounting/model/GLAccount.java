package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.GLAccountUsage;
import com.lipalater.loan.dto.accounting.glaccount.data.GLAccountData;
import com.lipalater.loan.dto.system.codevalue.data.CodeValueData;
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
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "acc_gl_account")
public class GLAccount extends AuditableEntity<GLAccount> {

  @Serial
  private static final long serialVersionUID = 840250984556918009L;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "parent_id")
  private GLAccount parent;

  @NotBlank
  @Size(max = 255)
  @Column(name = "name", nullable = false)
  private String name;

  @Size(max = 255)
  @Column(name = "name_decorated")
  private String nameDecorated;

  @Size(max = 255)
  @Column(name = "gl_code")
  @NotBlank
  private String glCode;

  @NotNull
  @Column(name = "disabled")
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

  @Size(max = 255)
  @Column(name = "external_id")
  private String externalId;

  @Column(name = "reconciliation_enabled")
  @NotNull
  private Boolean reconciliationEnabled;

  @OneToMany(fetch = FetchType.LAZY)
  @JoinColumn(name = "parent_id")
  private List<GLAccount> children;

  public GLAccountData toData() {
    return new GLAccountData(
        getId(),
        getName(),
        getParent() != null ? getParent().getId() : null,
        getGlCode(),
        getDisabled(),
        getManualEntriesAllowed(),
        getType(),
        getUsage(),
        getDescription(),
        getNameDecorated(),
        new CodeValueData(getTagId()));
  }

}
