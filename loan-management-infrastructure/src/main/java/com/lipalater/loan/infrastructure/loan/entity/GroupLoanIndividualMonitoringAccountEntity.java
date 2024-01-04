package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.io.Serial;
import java.math.BigDecimal;
import java.util.Set;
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
@Table(name = "glim_accounts", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"account_number"}, name = "FK_glim_id")})
public class GroupLoanIndividualMonitoringAccountEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = -2744003464416935078L;

  @Column(name = "account_number", nullable = false)
  private String accountNumber;

  @Column(name = "principal_amount")
  private BigDecimal principalAmount;

  @Column(name = "child_accounts_count")
  private Long childAccountsCount;

  @Column(name = "accepting_child")
  private Boolean isAcceptingChild;

  @OneToMany
  private Set<LoanEntity> childLoan;

  @Column(name = "loan_status_id", nullable = false)
  private Integer loanStatus;

  @Column(name = "application_id", nullable = true)
  private BigDecimal applicationId;
}
