package com.lipalater.loan.infrastructure.accounting.entity;

import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import com.lipalater.loan.infrastructure.common.entity.AuditableEntity;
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
@Table(name = "acc_gl_financial_activity_account")
public class FinancialActivityAccountEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = -2828523864260256822L;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "gl_account_id", nullable = false)
  @ToString.Exclude
  @NotNull
  private GLAccountEntity glAccount;

  @Column(name = "financial_activity_type", nullable = false)
  @NotNull
  @Enumerated(EnumType.STRING)
  private FinancialActivityType financialActivityType;
}
