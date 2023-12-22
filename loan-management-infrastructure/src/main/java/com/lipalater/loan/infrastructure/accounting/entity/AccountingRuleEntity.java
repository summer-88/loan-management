package com.lipalater.loan.infrastructure.accounting.entity;

import com.lipalater.loan.infrastructure.common.entity.AuditableEntity;
import com.lipalater.loan.infrastructure.organisation.entity.OfficeEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.util.ArrayList;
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
@Table(name = "acc_accounting_rule", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"name"}, name = "accounting_rule_name_unique")})
public class AccountingRuleEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = -6663707810620576343L;

  @NotBlank
  @Column(name = "name", nullable = false, length = 500)
  private String name;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "office_id", nullable = true)
  @ToString.Exclude
  private OfficeEntity office;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "debit_account_id", nullable = true)
  @ToString.Exclude
  private com.lipalater.loan.infrastructure.accounting.entity.GLAccountEntity accountToDebit;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "credit_account_id", nullable = true)
  @ToString.Exclude
  private com.lipalater.loan.infrastructure.accounting.entity.GLAccountEntity accountToCredit;

  @Column(name = "description", nullable = true)
  private String description;

  @Column(name = "system_defined", nullable = false)
  @NotNull
  private Boolean systemDefined;

  @Column(name = "allow_multiple_credits", nullable = false)
  @NotNull
  private Boolean allowMultipleCredits;

  @Column(name = "allow_multiple_debits", nullable = false)
  @NotNull
  private Boolean allowMultipleDebits;

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "accountingRule", orphanRemoval = true, fetch = FetchType.EAGER)
  private List<com.lipalater.loan.infrastructure.accounting.entity.AccountingRuleTagEntity> accountingRuleTags = new ArrayList<>();
}
