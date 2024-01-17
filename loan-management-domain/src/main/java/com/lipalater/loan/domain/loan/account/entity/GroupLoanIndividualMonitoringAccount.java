package com.lipalater.loan.domain.loan.account.entity;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.group.entity.Group;
import com.lipalater.loan.domain.loan.account.model.Loan;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.io.Serial;
import java.math.BigDecimal;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "glim_accounts", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"account_number"}, name = "FK_glim_id")})
public class GroupLoanIndividualMonitoringAccount extends
    BaseEntity<GroupLoanIndividualMonitoringAccount> {

  @Serial
  private static final long serialVersionUID = -7235543577000321L;

  @ManyToOne
  @JoinColumn(name = "group_id", nullable = false)
  private Group group;

  @Column(name = "account_number", nullable = false)
  private String accountNumber;

  @Column(name = "principal_amount")
  private BigDecimal principalAmount;

  @Column(name = "child_accounts_count")
  private Long childAccountsCount;

  @Column(name = "accepting_child")
  private Boolean isAcceptingChild;

  @OneToMany
  private Set<Loan> childLoan;

  @Column(name = "loan_status_id", nullable = false)
  private Integer loanStatus;

  @Column(name = "application_id", nullable = true)
  private BigDecimal applicationId;

  public GroupLoanIndividualMonitoringAccount() {
  }

  private GroupLoanIndividualMonitoringAccount(String accountNumber, Group group,
      BigDecimal principalAmount, Long childAccountsCount,
      Boolean isAcceptingChild, Integer loanStatus, BigDecimal applicationId) {
    this.accountNumber = accountNumber;
    this.group = group;
    this.principalAmount = principalAmount;
    this.childAccountsCount = childAccountsCount;
    this.isAcceptingChild = isAcceptingChild;
    this.loanStatus = loanStatus;
    this.applicationId = applicationId;
  }

  public static GroupLoanIndividualMonitoringAccount getInstance(String accountNumber, Group group,
      BigDecimal principalAmount, Long childAccountsCount, Boolean isAcceptingChild,
      Integer loanStatus, BigDecimal applicationId) {
    return new GroupLoanIndividualMonitoringAccount(accountNumber, group, principalAmount,
        childAccountsCount, isAcceptingChild,
        loanStatus, applicationId);
  }

}
