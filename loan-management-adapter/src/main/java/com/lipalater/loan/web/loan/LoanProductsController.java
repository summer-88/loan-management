package com.lipalater.loan.web.loan;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.loan.LoanProductService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.product.loan.GetLoanProductPageResponse;
import com.lipalater.loan.dto.product.loan.GetLoanProductsResponse;
import com.lipalater.loan.dto.product.loan.PostLoanProductsRequest;
import com.lipalater.loan.dto.product.loan.PutLoanProductsRequest;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Loan Products", description = "A Loan product is a template that is used when creating a loan. Much of the template definition can be overridden during loan creation.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/loanProducts")
public class LoanProductsController {

  private final LoanProductService loanProductService;

  @Operation(summary = "Create a Loan Product", description = """
      Depending of the Accounting Rule (accountingRule) selected, additional fields with details of the appropriate Ledger Account identifiers would need to be passed in.
            
      Mandatory Fields: name, shortName, currencyCode, digitsAfterDecimal, inMultiplesOf, principal, numberOfRepayments, repaymentEvery, repaymentFrequencyType, interestRatePerPeriod, interestRateFrequencyType, amortizationType, interestType, interestCalculationPeriodType, transactionProcessingStrategyCode, accountingRule, isInterestRecalculationEnabled, daysInYearType, daysInMonthType
            
      Optional Fields: inArrearsTolerance, graceOnPrincipalPayment, graceOnInterestPayment, graceOnInterestCharged, graceOnArrearsAgeing, charges, paymentChannelToFundSourceMappings, feeToIncomeAccountMappings, penaltyToIncomeAccountMappings, includeInBorrowerCycle, useBorrowerCycle,principalVariationsForBorrowerCycle, numberOfRepaymentVariationsForBorrowerCycle, interestRateVariationsForBorrowerCycle, multiDisburseLoan,maxTrancheCount, outstandingLoanBalance,overdueDaysForNPA,holdGuaranteeFunds, principalThresholdForLastInstalment, accountMovesOutOfNPAOnlyOnArrearsCompletion, canDefineInstallmentAmount, installmentAmountInMultiplesOf, allowAttributeOverrides, allowPartialPeriodInterestCalculation,dueDaysForRepaymentEvent,overDueDaysForRepaymentEvent,enableDownPayment,disbursedAmountPercentageDownPayment,enableAutoRepaymentForDownPayment,repaymentStartDateType,disableScheduleExtensionForDownPayment
            
      Additional Mandatory Fields for Cash(2) based accounting: fundSourceAccountId, loanPortfolioAccountId, interestOnLoanAccountId, incomeFromFeeAccountId, incomeFromPenaltyAccountId, writeOffAccountId, transfersInSuspenseAccountId, overpaymentLiabilityAccountId
            
      Additional Mandatory Fields for periodic (3) and upfront (4)accrual accounting: fundSourceAccountId, loanPortfolioAccountId, interestOnLoanAccountId, incomeFromFeeAccountId, incomeFromPenaltyAccountId, writeOffAccountId, receivableInterestAccountId, receivableFeeAccountId, receivablePenaltyAccountId, transfersInSuspenseAccountId, overpaymentLiabilityAccountId
            
      Additional Mandatory Fields if interest recalculation is enabled(true): interestRecalculationCompoundingMethod, rescheduleStrategyMethod, recalculationRestFrequencyType
            
      Additional Optional Fields if interest recalculation is enabled(true): isArrearsBasedOnOriginalSchedule, preClosureInterestCalculationStrategy
            
      Additional Optional Fields if interest recalculation is enabled(true) and recalculationRestFrequencyType is not same as repayment period: recalculationRestFrequencyInterval, recalculationRestFrequencyDate
            
      Additional Optional Fields if interest recalculation is enabled(true) and interestRecalculationCompoundingMethod is enabled: recalculationCompoundingFrequencyType
            
      Additional Optional Fields if interest recalculation is enabled(true) and interestRecalculationCompoundingMethod is enabled and recalculationCompoundingFrequencyType is not same as repayment period: recalculationCompoundingFrequencyInterval, recalculationCompoundingFrequencyDate
            
      Additional Mandatory Fields if Hold Guarantee funds is enabled(true): mandatoryGuarantee
            
      Additional Optional Fields if Hold Guarantee funds is enabled(true): minimumGuaranteeFromOwnFunds,minimumGuaranteeFromGuarantor
      """)
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping(value = "", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> createLoanProduct(
      @RequestBody @Validated PostLoanProductsRequest postLoanProductsRequest) {
    return loanProductService.createLoanProduct(postLoanProductsRequest);
  }

  @Operation(summary = "Retrieve a Loan Product", description = """
      Retrieves a Loan Product
            
      Example Requests:
            
      loanProducts/1
            
      loanProducts/1?template=true
            
      loanProducts/1?fields=name,description,numberOfRepayments
      """)
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "{loanProductId}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<GetLoanProductsResponse> getProductDetail(
      @PathVariable("loanProductId") Long loanProductId) {
    return loanProductService.retrieveLoanProduct(loanProductId);
  }

  @Operation(summary = "Update a Loan Product", description = "Updates a Loan Product")
  @ApiResponse(responseCode = "200", description = "OK")
  @PutMapping(value = "{loanProductId}", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> updateLoanProduct(@PathVariable("loanProductId") Long loanProductId,
      @RequestBody @Validated PutLoanProductsRequest putLoanProductsRequest) {
    return loanProductService.updateLoanProduct(loanProductId, putLoanProductsRequest);
  }

  @Operation(summary = "List Loan Products", description = """
      Lists Loan Products

      Example Requests:

      loanProducts

      loanProducts?fields=name,description,interestRateFrequencyType,amortizationType""")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "", produces = APPLICATION_JSON_VALUE)
  public PageResponse<GetLoanProductPageResponse> getProductPage(PageQuery pageQuery) {
    return loanProductService.retrieveAllLoanProducts(pageQuery.getPageSize(),
        pageQuery.getPageIndex());
  }
}
