package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import java.math.BigDecimal;
import java.util.Set;

public final class GroupLoanIndividualMonitoringAccount extends BaseModel {

  private String accountNumber;

  private BigDecimal principalAmount;

  private Long childAccountsCount;

  private Boolean isAcceptingChild;

  private Set<Loan> childLoan;

  private Integer loanStatus;

  private BigDecimal applicationId;

  private GroupLoanIndividualMonitoringAccount() {
  }

  private GroupLoanIndividualMonitoringAccount(String accountNumber, BigDecimal principalAmount,
      Long childAccountsCount,
      Boolean isAcceptingChild, Integer loanStatus, BigDecimal applicationId) {
    this.accountNumber = accountNumber;
    this.principalAmount = principalAmount;
    this.childAccountsCount = childAccountsCount;
    this.isAcceptingChild = isAcceptingChild;
    this.loanStatus = loanStatus;
    this.applicationId = applicationId;
  }

  public static GroupLoanIndividualMonitoringAccount getInstance(String accountNumber,
      BigDecimal principalAmount,
      Long childAccountsCount, Boolean isAcceptingChild, Integer loanStatus,
      BigDecimal applicationId) {
    return new GroupLoanIndividualMonitoringAccount(accountNumber, principalAmount,
        childAccountsCount, isAcceptingChild,
        loanStatus, applicationId);
  }

  public String getAccountNumber() {
    return accountNumber;
  }


  public void setAccountNumber(String accountNumber) {
    this.accountNumber = accountNumber;
  }

  public Set<Loan> getChildLoan() {
    return childLoan;
  }

  public void setChildLoan(Set<Loan> childLoan) {
    this.childLoan = childLoan;
  }

  public BigDecimal getPrincipalAmount() {
    return principalAmount;
  }

  public void setPrincipalAmount(BigDecimal principalAmount) {
    this.principalAmount = principalAmount;
  }

  public Long getChildAccountsCount() {
    return childAccountsCount;
  }

  public void setChildAccountsCount(Long childAccountsCount) {
    this.childAccountsCount = childAccountsCount;
  }

  public Boolean getIsAcceptingChild() {
    return isAcceptingChild;
  }

  public void setIsAcceptingChild(Boolean isAcceptingChild) {
    this.isAcceptingChild = isAcceptingChild;
  }

  public Integer getLoanStatus() {
    return loanStatus;
  }

  public void setLoanStatus(Integer loanStatus) {
    this.loanStatus = loanStatus;
  }

  public BigDecimal getApplicationId() {
    return applicationId;
  }

  public void setApplicationId(BigDecimal applicationId) {
    this.applicationId = applicationId;
  }
}
