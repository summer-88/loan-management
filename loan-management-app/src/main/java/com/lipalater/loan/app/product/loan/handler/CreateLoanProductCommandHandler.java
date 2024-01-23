package com.lipalater.loan.app.product.loan.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.product.loan.command.CreateLoanProductCommand;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.model.ProductToGLAccountMapping;
import com.lipalater.loan.domain.accounting.repository.ProductToGLAccountMappingRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.comp.AprCalculator;
import com.lipalater.loan.domain.loan.model.FloatingRate;
import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.loan.model.Rate;
import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.product.repository.LoanProductRepository;
import com.lipalater.loan.domain.loan.service.FindDomainService;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.util.BigDecimalUtil;
import com.lipalater.loan.dto.accounting.enums.AccrualAccountsForLoan;
import com.lipalater.loan.dto.accounting.enums.CashAccountsForLoan;
import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.PortfolioProductType;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.product.loan.ChargeToGLAccountMapper;
import com.lipalater.loan.dto.product.loan.PaymentTypeToGLAccountMapper;
import com.lipalater.loan.dto.product.loan.PostLoanProductsRequest;
import com.lipalater.loan.dto.product.loan.enums.AccountingRuleType;
import com.lipalater.loan.dto.product.loan.enums.InterestRecalculationCompoundingMethod;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.product.loan.enums.RecalculationFrequencyType;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN_PRODUCT, action = ActionName.CREATE)
public class CreateLoanProductCommandHandler implements
    CommandSourceHandler<CreateLoanProductCommand, Result> {

  private final FindDomainService findDomainService;

  private final AprCalculator aprCalculator;

  private final LoanProductRepository loanProductRepository;

  private final ProductToGLAccountMappingRepository productToGLAccountMappingRepository;

  @Transactional
  @Override
  public SingleResponse<Result> processCommand(CreateLoanProductCommand command) {
    PostLoanProductsRequest postLoanProductsRequest = command.getPostLoanProductsRequest();
    loanProductRepository.findFirstByName(postLoanProductsRequest.getName())
        .ifPresent(loanProduct -> {
          throw ExceptionFactory.validationFailed("Loan product with name already exists");
        });
    loanProductRepository.findFirstByShortName(postLoanProductsRequest.getShortName())
        .ifPresent(loanProduct -> {
          throw ExceptionFactory.validationFailed("Loan product with short name already exists");
        });
    String currencyCode = postLoanProductsRequest.getCurrencyCode();
    validateLoanProduct(postLoanProductsRequest);
    Fund fund = findDomainService.findFundByIdIfProvided(postLoanProductsRequest.getFundId());
    List<ChargeProduct> chargeProducts = findDomainService.assembleListOfProductCharges(
        postLoanProductsRequest.getCharges());
    for (ChargeProduct chargeProduct : chargeProducts) {
      if (!chargeProduct.getCurrencyCode().equals(currencyCode)) {
        throw ExceptionFactory.validationFailed(
            "Currency code for charge product must be the same as the loan product");
      }
    }
    ProductGroup productGroup = findDomainService.findProductGroupByIdIfProvided(
        postLoanProductsRequest.getProductGroupId());
    List<Rate> rates = findDomainService.assembleListOfProductRates(
        postLoanProductsRequest.getRates());
    FloatingRate floatingRate = findDomainService.findFloatingRateByIdIfProvided(
        postLoanProductsRequest.getFloatingRatesId());
    LoanProduct loanProduct = LoanProduct.assembleFromJson(fund, productGroup, chargeProducts,
        postLoanProductsRequest, aprCalculator, floatingRate, rates);
    loanProduct.updateLoanProductInRelatedClasses();
    loanProduct = loanProductRepository.save(loanProduct);
    this.createLoanProductToGLAccountMapping(loanProduct.getId(), postLoanProductsRequest);
    return SingleResponse.of(Result.builder().resourceId(loanProduct.getId()).build());
  }

  private void validateLoanProduct(PostLoanProductsRequest postLoanProductsRequest) {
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


  private void createLoanProductToGLAccountMapping(final Long loanProductId,
      PostLoanProductsRequest postLoanProductsRequest) {
    AccountingRuleType accountingRuleType = postLoanProductsRequest.getAccountingRule();
    switch (accountingRuleType) {
      case NONE:
        break;
      case CASH_BASED:
        // asset
        this.saveLoanToAssetAccountMapping(postLoanProductsRequest.getFundSourceAccountId(),
            loanProductId, CashAccountsForLoan.FUND_SOURCE.getValue());
        this.saveLoanToAssetAccountMapping(postLoanProductsRequest.getLoanPortfolioAccountId(),
            loanProductId, CashAccountsForLoan.LOAN_PORTFOLIO.getValue());
        this.saveLoanToAssetAccountMapping(
            postLoanProductsRequest.getTransfersInSuspenseAccountId(),
            loanProductId, CashAccountsForLoan.TRANSFERS_SUSPENSE.getValue());

        // income
        this.saveLoanToIncomeAccountMapping(postLoanProductsRequest.getInterestOnLoanAccountId(),
            loanProductId, CashAccountsForLoan.INTEREST_ON_LOANS.getValue());
        this.saveLoanToIncomeAccountMapping(postLoanProductsRequest.getIncomeFromFeeAccountId(),
            loanProductId, CashAccountsForLoan.INCOME_FROM_FEES.getValue());
        this.saveLoanToIncomeAccountMapping(postLoanProductsRequest.getIncomeFromPenaltyAccountId(),
            loanProductId, CashAccountsForLoan.INCOME_FROM_PENALTIES.getValue());
        this.saveLoanToIncomeAccountMapping(
            postLoanProductsRequest.getIncomeFromRecoveryAccountId(),
            loanProductId, CashAccountsForLoan.INCOME_FROM_RECOVERY.getValue());

        // expense
        this.saveLoanToExpenseAccountMapping(postLoanProductsRequest.getWriteOffAccountId(),
            loanProductId, CashAccountsForLoan.LOSSES_WRITTEN_OFF.getValue());
        this.saveLoanToExpenseAccountMapping(postLoanProductsRequest.getGoodwillCreditAccountId(),
            loanProductId, CashAccountsForLoan.GOODWILL_CREDIT.getValue());

        // liabilities
        this.saveLoanToLiabilityAccountMapping(
            postLoanProductsRequest.getOverpaymentLiabilityAccountId(),
            loanProductId, CashAccountsForLoan.OVERPAYMENT.getValue());

        // payment channel to fund source mappings
        this.savePaymentChannelToFundSourceMappings(loanProductId, postLoanProductsRequest);
        this.saveChargesToGLAccountMappings(loanProductId, postLoanProductsRequest);
        break;
      case ACCRUAL_UPFRONT:
      case ACCRUAL_PERIODIC:
        // assets (including receivables)
        this.saveLoanToAssetAccountMapping(postLoanProductsRequest.getFundSourceAccountId(),
            loanProductId, AccrualAccountsForLoan.FUND_SOURCE.getValue());
        this.saveLoanToAssetAccountMapping(postLoanProductsRequest.getLoanPortfolioAccountId(),
            loanProductId, AccrualAccountsForLoan.LOAN_PORTFOLIO.getValue());
        this.saveLoanToAssetAccountMapping(
            postLoanProductsRequest.getTransfersInSuspenseAccountId(),
            loanProductId, AccrualAccountsForLoan.TRANSFERS_SUSPENSE.getValue());
        this.saveLoanToAssetAccountMapping(postLoanProductsRequest.getReceivableInterestAccountId(),
            loanProductId, AccrualAccountsForLoan.INTEREST_RECEIVABLE.getValue());
        this.saveLoanToAssetAccountMapping(postLoanProductsRequest.getReceivableFeeAccountId(),
            loanProductId, AccrualAccountsForLoan.FEES_RECEIVABLE.getValue());
        this.saveLoanToAssetAccountMapping(postLoanProductsRequest.getReceivablePenaltyAccountId(),
            loanProductId, AccrualAccountsForLoan.PENALTIES_RECEIVABLE.getValue());

        // income
        this.saveLoanToIncomeAccountMapping(postLoanProductsRequest.getInterestOnLoanAccountId(),
            loanProductId, AccrualAccountsForLoan.INTEREST_ON_LOANS.getValue());
        this.saveLoanToIncomeAccountMapping(postLoanProductsRequest.getIncomeFromFeeAccountId(),
            loanProductId, AccrualAccountsForLoan.INCOME_FROM_FEES.getValue());
        this.saveLoanToIncomeAccountMapping(postLoanProductsRequest.getIncomeFromPenaltyAccountId(),
            loanProductId, AccrualAccountsForLoan.INCOME_FROM_PENALTIES.getValue());
        this.saveLoanToIncomeAccountMapping(
            postLoanProductsRequest.getIncomeFromRecoveryAccountId(),
            loanProductId, AccrualAccountsForLoan.INCOME_FROM_RECOVERY.getValue());

        // expense
        this.saveLoanToExpenseAccountMapping(postLoanProductsRequest.getWriteOffAccountId(),
            loanProductId, AccrualAccountsForLoan.LOSSES_WRITTEN_OFF.getValue());
        this.saveLoanToExpenseAccountMapping(postLoanProductsRequest.getGoodwillCreditAccountId(),
            loanProductId, AccrualAccountsForLoan.GOODWILL_CREDIT.getValue());

        // liabilities
        this.saveLoanToLiabilityAccountMapping(
            postLoanProductsRequest.getOverpaymentLiabilityAccountId(),
            loanProductId, AccrualAccountsForLoan.OVERPAYMENT.getValue());

        // payment channel to fund source mappings
        this.savePaymentChannelToFundSourceMappings(loanProductId, postLoanProductsRequest);
        this.saveChargesToGLAccountMappings(loanProductId, postLoanProductsRequest);
        break;
      default:
        break;
    }
  }

  private void saveLoanToAssetAccountMapping(Long accountId, Long productId,
      int placeHolderTypeId) {
    this.saveProductToAccountMapping(accountId, productId, placeHolderTypeId, GLAccountType.ASSET,
        PortfolioProductType.LOAN);
  }

  public void saveLoanToIncomeAccountMapping(Long accountId, Long productId,
      int placeHolderTypeId) {
    saveProductToAccountMapping(accountId, productId, placeHolderTypeId, GLAccountType.INCOME,
        PortfolioProductType.LOAN);
  }

  public void saveLoanToExpenseAccountMapping(Long accountId, Long productId,
      int placeHolderTypeId) {
    saveProductToAccountMapping(accountId, productId, placeHolderTypeId, GLAccountType.EXPENSE,
        PortfolioProductType.LOAN);
  }

  public void saveLoanToLiabilityAccountMapping(Long accountId, Long productId,
      int placeHolderTypeId) {
    saveProductToAccountMapping(accountId, productId, placeHolderTypeId, GLAccountType.LIABILITY,
        PortfolioProductType.LOAN);
  }

  private void saveProductToAccountMapping(final Long accountId, final Long productId,
      final int placeHolderTypeId, final GLAccountType expectedAccountType,
      final PortfolioProductType portfolioProductType) {
    if (accountId != null) {
      GLAccount glAccount = findDomainService.findGLAccountByIdIfProvided(accountId);
      if (glAccount.getType() != expectedAccountType) {
        throw ExceptionFactory.validationFailed("Account type must be " + expectedAccountType);
      }
      ProductToGLAccountMapping accountMapping = new ProductToGLAccountMapping(glAccount, productId,
          portfolioProductType, placeHolderTypeId);
      productToGLAccountMappingRepository.save(accountMapping);
    }
  }

  private void savePaymentChannelToFundSourceMappings(final Long loanProductId,
      PostLoanProductsRequest postLoanProductsRequest) {
    List<PaymentTypeToGLAccountMapper> paymentChannelToFundSourceMappings = postLoanProductsRequest.getPaymentChannelToFundSourceMappings();
    for (PaymentTypeToGLAccountMapper paymentChannelToFundSourceMapping : paymentChannelToFundSourceMappings) {
      Long paymentTypeId = paymentChannelToFundSourceMapping.getPaymentTypeId();
      Long paymentTypeSpecificFundAccountId = paymentChannelToFundSourceMapping.getFundSourceAccountId();
      savePaymentChannelToFundSourceMapping(loanProductId, paymentTypeId,
          paymentTypeSpecificFundAccountId, PortfolioProductType.LOAN);
    }
  }

  private void savePaymentChannelToFundSourceMapping(Long productId, Long paymentTypeId,
      Long paymentTypeSpecificFundAccountId, PortfolioProductType portfolioProductType) {
    PaymentType paymentType = findDomainService.findPaymentTypeByIdIfProvided(paymentTypeId);
    GLAccount glAccount = findDomainService.findGLAccountByIdIfProvided(
        paymentTypeSpecificFundAccountId);
    ProductToGLAccountMapping accountMapping = new ProductToGLAccountMapping(glAccount,
        productId, portfolioProductType, CashAccountsForLoan.FUND_SOURCE.getValue(), paymentType);
    productToGLAccountMappingRepository.save(accountMapping);
  }

  private void saveChargesToGLAccountMappings(Long loanProductId,
      PostLoanProductsRequest postLoanProductsRequest) {
    List<ChargeToGLAccountMapper> feeToIncomeAccountMappings = postLoanProductsRequest.getFeeToIncomeAccountMappings();
    for (ChargeToGLAccountMapper feeToIncomeAccountMapping : feeToIncomeAccountMappings) {
      Long chargeProductId = feeToIncomeAccountMapping.getChargeId();
      Long incomeAccountId = feeToIncomeAccountMapping.getIncomeAccountId();
      saveChargeToFundSourceMapping(loanProductId, chargeProductId, incomeAccountId,
          PortfolioProductType.LOAN, CashAccountsForLoan.INCOME_FROM_FEES);
    }
    List<ChargeToGLAccountMapper> penaltyToIncomeAccountMappings = postLoanProductsRequest.getPenaltyToIncomeAccountMappings();
    for (ChargeToGLAccountMapper penaltyToIncomeAccountMapping : penaltyToIncomeAccountMappings) {
      Long chargeProductId = penaltyToIncomeAccountMapping.getChargeId();
      Long incomeAccountId = penaltyToIncomeAccountMapping.getIncomeAccountId();
      saveChargeToFundSourceMapping(loanProductId, chargeProductId, incomeAccountId,
          PortfolioProductType.LOAN, CashAccountsForLoan.INCOME_FROM_PENALTIES);
    }
  }

  private void saveChargeToFundSourceMapping(Long loanProductId, Long chargeProductId,
      Long incomeAccountId,
      final PortfolioProductType portfolioProductType, CashAccountsForLoan placeHolderAccountType) {
    final ChargeProduct chargeProduct = findDomainService.findChargeProductByIdIfProvided(
        chargeProductId);
    GLAccount glAccount = findDomainService.findGLAccountByIdIfProvided(incomeAccountId);

    ProductToGLAccountMapping accountMapping = new ProductToGLAccountMapping(glAccount,
        loanProductId,
        portfolioProductType, placeHolderAccountType.getValue(), chargeProduct);
    this.productToGLAccountMappingRepository.save(accountMapping);
  }

}
