package com.lipalater.loan.domain.loan.account.model;


import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.loan.rescheduleloan.model.LoanRescheduleRequest;

public class LoanRescheduleRequestToTermVariationMapping extends BaseModel {

  private LoanRescheduleRequest loanRescheduleRequest;

  private LoanTermVariations loanTermVariations;

  protected LoanRescheduleRequestToTermVariationMapping() {

  }

  private LoanRescheduleRequestToTermVariationMapping(
      final LoanRescheduleRequest loanRescheduleRequest,
      final LoanTermVariations loanTermVariations) {
    this.loanRescheduleRequest = loanRescheduleRequest;
    this.loanTermVariations = loanTermVariations;
  }

  public static LoanRescheduleRequestToTermVariationMapping createNew(
      final LoanRescheduleRequest loanRescheduleRequest,
      final LoanTermVariations loanTermVariation) {
    return new LoanRescheduleRequestToTermVariationMapping(loanRescheduleRequest,
        loanTermVariation);
  }

  public LoanTermVariations getLoanTermVariations() {
    return this.loanTermVariations;
  }

  public LoanRescheduleRequest getLoanRescheduleRequest() {
    return loanRescheduleRequest;
  }
}
