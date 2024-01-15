package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.domain.organisation.model.Office;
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
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "acc_accounting_rule", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"name"}, name = "accounting_rule_name_unique")})
public class AccountingRule extends AuditableEntity<AccountingRule> {

  @Serial
  private static final long serialVersionUID = -4473157019792710585L;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "office_id", nullable = true)
  private Office office;

  @NotBlank
  @Column(name = "name", nullable = false, length = 500)
  private String name;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "debit_account_id", nullable = true)
  private GLAccount accountToCredit;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "credit_account_id", nullable = true)
  private GLAccount accountToDebit;

  @Column(name = "description", nullable = true)
  private String description;

  @NotNull
  @Column(name = "system_defined", nullable = false)
  private Boolean systemDefined = Boolean.FALSE;

  @NotNull
  @Column(name = "allow_multiple_credits", nullable = false)
  private Boolean allowMultipleCredits = Boolean.FALSE;

  @NotNull
  @Column(name = "allow_multiple_debits", nullable = false)
  private Boolean allowMultipleDebits = Boolean.FALSE;

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "accountingRule", orphanRemoval = true, fetch = FetchType.EAGER)
  private List<AccountingRuleTag> accountingRuleTags = new ArrayList<>();

}
