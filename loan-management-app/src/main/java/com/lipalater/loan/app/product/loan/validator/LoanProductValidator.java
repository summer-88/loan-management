package com.lipalater.loan.app.product.loan.validator;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.util.BigDecimalUtil;
import com.lipalater.loan.dto.product.loan.PostLoanProductsRequest;
import com.lipalater.loan.dto.product.loan.enums.InterestRecalculationCompoundingMethod;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.product.loan.enums.RecalculationFrequencyType;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.stereotype.Component;

@Component
public class LoanProductValidator {

  public void validateLoanProduct(PostLoanProductsRequest postLoanProductsRequest) {
    final LocalDate startDate = postLoanProductsRequest.getStartDate();
    final LocalDate closeDate = postLoanProductsRequest.getCloseDate();

    if (startDate != null && closeDate != null && (closeDate.isBefore(startDate))) {
      throw ExceptionFactory.validationFailed(
          "Loan product close date cannot be before the start date");
    }
    BigDecimal principalAmount = postLoanProductsRequest.getPrincipal();
    BigDecimal minPrincipalAmount = postLoanProductsRequest.getMinPrincipal();
    BigDecimal maxPrincipalAmount = postLoanProductsRequest.getMaxPrincipal();
    if (BigDecimalUtil.isLessThan(principalAmount, minPrincipalAmount)) {
      throw ExceptionFactory.validationFailed(
          "Principal must not be less than the minimum value " + minPrincipalAmount);
    }
    if (BigDecimalUtil.isGreaterThan(principalAmount, maxPrincipalAmount)) {
      throw ExceptionFactory.validationFailed(
          "Principal must not be more than maximum value " + maxPrincipalAmount);
    }
    Integer numberOfRepayments = postLoanProductsRequest.getNumberOfRepayments();
    Integer minNumberOfRepayments = postLoanProductsRequest.getMinNumberOfRepayments();
    Integer maxNumberOfRepayments = postLoanProductsRequest.getMaxNumberOfRepayments();
    if (numberOfRepayments < minNumberOfRepayments) {
      throw ExceptionFactory.validationFailed(
          "Number of repayments must not be less than the minimum value " + minNumberOfRepayments);
    }
    if (numberOfRepayments > maxNumberOfRepayments) {
      throw ExceptionFactory.validationFailed(
          "Number of repayments must not be more than maximum value " + maxNumberOfRepayments);
    }
    Boolean isInterestRecalculationEnabled = postLoanProductsRequest.getIsInterestRecalculationEnabled();
    boolean isEqualAmortization = postLoanProductsRequest.isEqualAmortization();
    if (Boolean.TRUE.equals(isInterestRecalculationEnabled)) {
      if (isEqualAmortization) {
        throw ExceptionFactory.validationFailed(
            "Equal Amortization does not support interest.recalculation");
      }
    }
    InterestRecalculationCompoundingMethod compoundingMethod = postLoanProductsRequest.getInterestRecalculationCompoundingMethod();
    RecalculationFrequencyType recalculationRestFrequencyType = postLoanProductsRequest.getRecalculationRestFrequencyType();
    if (!recalculationRestFrequencyType.isSameAsRepayment()) {
      Integer recurrenceInterval = postLoanProductsRequest.getRecalculationRestFrequencyInterval();
      if (recurrenceInterval == null) {
        throw ExceptionFactory.validationFailed("recalculationRestFrequencyInterval is required");
      }
    }
    RecalculationFrequencyType compoundingFrequencyType = RecalculationFrequencyType.INVALID;
    if (compoundingMethod.isCompoundingEnabled()) {
      compoundingFrequencyType = postLoanProductsRequest.getRecalculationCompoundingFrequencyType();
      if (compoundingFrequencyType == null) {
        throw ExceptionFactory.validationFailed(
            "recalculationCompoundingFrequencyType is required");
      }
      if (!compoundingFrequencyType.isSameAsRepayment()) {
        PeriodFrequencyType repaymentFrequencyType = postLoanProductsRequest.getRepaymentFrequencyType();
        if (!compoundingFrequencyType.isSameFrequency(repaymentFrequencyType)) {
          throw ExceptionFactory.validationFailed(
              "recalculationCompoundingFrequencyType must be same as repaymentFrequencyType");
        }
      }
    }
    if (!compoundingFrequencyType.isSameAsRepayment()) {
      Integer recurrenceInterval = postLoanProductsRequest.getRecalculationCompoundingFrequencyInterval();
      Integer repaymentEvery = postLoanProductsRequest.getRepaymentEvery();
      if (recurrenceInterval == null) {
        throw ExceptionFactory.validationFailed(
            "recalculationCompoundingFrequencyInterval is required");
      }
      if (repaymentEvery == null) {
        throw ExceptionFactory.validationFailed("repaymentEvery is required");
      }
      if (recurrenceInterval % repaymentEvery != 0) {
        throw ExceptionFactory.validationFailed(
            "recalculationCompoundingFrequencyInterval must be a multiple of repaymentEvery");
      }
    }
  }
}
