package com.lipalater.loan.infrastructure.accounting.entity;

import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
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
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "acc_rule_tags", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"acc_rule_id", "tag_id",
        "journal_type"}, name = "UNIQUE_ACCOUNT_RULE_TAGS")})
public class AccountingRuleTagEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = -4266961357610940220L;

  @ManyToOne
  @JoinColumn(name = "acc_rule_id", nullable = false)
  @ToString.Exclude
  @NotNull
  private AccountingRuleEntity accountingRule;

  @Column(name = "tag_id", nullable = false)
  @NotNull
  private Long tagId;

  @Column(name = "journal_type", nullable = false)
  @Enumerated(EnumType.STRING)
  @NotNull
  private JournalEntryType journalEntryType;
}
