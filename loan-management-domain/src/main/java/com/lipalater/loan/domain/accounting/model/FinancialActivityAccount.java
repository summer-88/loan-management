package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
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
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "acc_gl_financial_activity_account")
public class FinancialActivityAccount extends AuditableEntity<FinancialActivityAccount> {

  @Serial
  private static final long serialVersionUID = 7282907332335043105L;
  @NotNull
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "gl_account_id", nullable = false)
  private GLAccount glAccount;
  @NotNull
  @Enumerated(EnumType.STRING)
  @Column(name = "financial_activity_type", nullable = false)
  private FinancialActivityType financialActivityType;

}
