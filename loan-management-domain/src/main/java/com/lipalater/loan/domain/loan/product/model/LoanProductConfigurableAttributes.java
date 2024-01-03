package com.lipalater.loan.domain.loan.product.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.dto.data.AllowAttributeOverrides;
import com.lipalater.loan.dto.loan.product.PostLoanProductsRequest;
import java.io.Serial;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false)
public class LoanProductConfigurableAttributes extends BaseModel {

  @Serial
  private static final long serialVersionUID = 4162015494019259017L;

  private LoanProduct loanProduct;
  private Boolean amortizationType;
  private Boolean interestType;
  private Boolean transactionProcessingStrategy;
  private Boolean interestCalculationPeriodType;
  private Boolean inArrearsTolerance;
  private Boolean repaymentEvery;
  private Boolean graceOnPrincipalAndInterestPayment;
  private Boolean graceOnArrearsAgeing;

  public LoanProductConfigurableAttributes(Boolean amortization, Boolean interestMethod,
      Boolean transactionProcessingStrategy,
      Boolean interestCalcPeriod, Boolean arrearsTolerance, Boolean repaymentEvery,
      Boolean graceOnPrincipalAndInterestPayment,
      Boolean graceOnArrearsAging) {
    this.amortizationType = amortization;
    this.interestType = interestMethod;
    this.inArrearsTolerance = arrearsTolerance;
    this.graceOnArrearsAgeing = graceOnArrearsAging;
    this.interestCalculationPeriodType = interestCalcPeriod;
    this.graceOnPrincipalAndInterestPayment = graceOnPrincipalAndInterestPayment;
    this.repaymentEvery = repaymentEvery;
    this.transactionProcessingStrategy = transactionProcessingStrategy;
  }

  public static LoanProductConfigurableAttributes populateDefaultsForConfigurableAttributes() {
    final Boolean amortization = true;
    final Boolean interestMethod = true;
    final Boolean transactionProcessingStrategy = true;
    final Boolean interestCalcPeriod = true;
    final Boolean arrearsTolerance = true;
    final Boolean repaymentEvery = true;
    final Boolean graceOnPrincipalAndInterestPayment = true;
    final Boolean graceOnArrearsAging = true;

    return new LoanProductConfigurableAttributes(amortization, interestMethod,
        transactionProcessingStrategy, interestCalcPeriod,
        arrearsTolerance, repaymentEvery, graceOnPrincipalAndInterestPayment, graceOnArrearsAging);
  }

  public static LoanProductConfigurableAttributes createFrom(
      PostLoanProductsRequest postLoanProductsRequest) {
    AllowAttributeOverrides allowAttributeOverrides = postLoanProductsRequest.getAllowAttributeOverrides();
    final Boolean amortization = allowAttributeOverrides.isAmortizationType();
    final Boolean interestMethod = allowAttributeOverrides.isInterestType();
    final Boolean transactionProcessingStrategy = allowAttributeOverrides.isTransactionProcessingStrategyCode();
    final Boolean interestCalcPeriod = allowAttributeOverrides.isInterestCalculationPeriodType();
    final Boolean arrearsTolerance = allowAttributeOverrides.isInArrearsTolerance();
    final Boolean repaymentEvery = allowAttributeOverrides.isRepaymentEvery();
    final Boolean graceOnPrincipalAndInterestPayment = allowAttributeOverrides.isGraceOnPrincipalAndInterestPayment();
    final Boolean graceOnArrearsAging = allowAttributeOverrides.isGraceOnArrearsAgeing();

    return new LoanProductConfigurableAttributes(amortization, interestMethod,
        transactionProcessingStrategy, interestCalcPeriod,
        arrearsTolerance, repaymentEvery, graceOnPrincipalAndInterestPayment, graceOnArrearsAging);
  }

  public void updateLoanProduct(final LoanProduct loanProduct) {
    this.loanProduct = loanProduct;
  }
}
