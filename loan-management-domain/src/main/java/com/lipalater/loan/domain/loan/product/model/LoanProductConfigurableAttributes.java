package com.lipalater.loan.domain.loan.product.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.dto.data.AllowAttributeOverrides;
import com.lipalater.loan.dto.product.loan.PostLoanProductsRequest;
import com.lipalater.loan.dto.product.loan.data.LoanProductConfigurableAttributesData;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_product_loan_configurable_attributes")
public class LoanProductConfigurableAttributes extends
    BaseEntity<LoanProductConfigurableAttributes> {

  @Serial
  private static final long serialVersionUID = 4162015494019259017L;

  @OneToOne
  @JoinColumn(name = "loan_product_id", nullable = false)
  private LoanProduct loanProduct;
  @Column(name = "amortization_method_enum")
  private Boolean amortizationType;
  @Column(name = "interest_method_enum")
  private Boolean interestType;
  @Column(name = "loan_transaction_strategy_code")
  private Boolean transactionProcessingStrategy;
  @Column(name = "interest_calculated_in_period_enum")
  private Boolean interestCalculationPeriodType;
  @Column(name = "in_arrears_tolerance_amount")
  private Boolean inArrearsTolerance;
  @Column(name = "repay_every")
  private Boolean repaymentEvery;
  @Column(name = "moratorium")
  private Boolean graceOnPrincipalAndInterestPayment;
  @Column(name = "grace_on_arrears_ageing")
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

  public LoanProductConfigurableAttributesData toData() {
    return new LoanProductConfigurableAttributesData(getId(), getLoanProduct().getId(),
        this.amortizationType, this.interestType,
        this.transactionProcessingStrategy, this.interestCalculationPeriodType,
        this.inArrearsTolerance, this.repaymentEvery, this.graceOnPrincipalAndInterestPayment,
        this.graceOnArrearsAgeing);
  }
}
