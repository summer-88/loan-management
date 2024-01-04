package com.lipalater.loan.domain.loan.account.model;


import com.lipalater.loan.domain.loan.model.Money;
import lombok.Getter;
import lombok.Setter;

public class PrincipalInterest {

  @Getter
  private final Money principal;
  private final Money interest;
  @Getter
  private final Money interestPaymentDueToGrace;
  @Getter
  @Setter
  private Money rescheduleInterestPortion;

  public PrincipalInterest(final Money principal, final Money interest,
      final Money interestPaymentDueToGrace) {
    this.principal = principal;
    this.interest = interest;
    this.interestPaymentDueToGrace = interestPaymentDueToGrace;
  }

  public Money getInterest() {
    return this.interest;
  }

}
