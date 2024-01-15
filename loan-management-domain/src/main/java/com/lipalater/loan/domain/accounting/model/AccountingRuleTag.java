package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Setter
@Getter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "acc_rule_tags", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"acc_rule_id", "tag_id",
        "journal_type"}, name = "UNIQUE_ACCOUNT_RULE_TAGS")})
public class AccountingRuleTag extends BaseEntity<AccountingRuleTag> {

  @Serial
  private static final long serialVersionUID = 8312161349797901693L;

  @NotNull
  @ManyToOne
  @JoinColumn(name = "acc_rule_id", nullable = false)
  private AccountingRule accountingRule;

  @NotNull
  @Column(name = "tag_id", nullable = false)
  private Long tagId;

  @NotNull
  @Enumerated(EnumType.STRING)
  @Column(name = "journal_type", nullable = false)
  private JournalEntryType journalEntryType;

}
