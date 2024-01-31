package com.lipalater.loan.domain.loan.product.service;

import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.model.ProductToGLAccountMapping;
import com.lipalater.loan.domain.accounting.repository.ProductToGLAccountMappingRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.product.model.LoanProductBorrowerCycleVariations;
import com.lipalater.loan.domain.loan.product.model.LoanProductConfigurableAttributes;
import com.lipalater.loan.domain.loan.product.model.LoanProductFloatingRates;
import com.lipalater.loan.domain.loan.product.model.LoanProductGuaranteeDetails;
import com.lipalater.loan.domain.loan.product.model.LoanProductInterestRecalculationDetails;
import com.lipalater.loan.domain.loan.product.model.LoanProductRelatedDetail;
import com.lipalater.loan.domain.loan.product.model.LoanProductVariableInstallmentConfig;
import com.lipalater.loan.domain.loan.product.repository.LoanProductRepository;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.dto.accounting.enums.AccrualAccountsForLoan;
import com.lipalater.loan.dto.accounting.enums.CashAccountsForLoan;
import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.PortfolioProductType;
import com.lipalater.loan.dto.accounting.glaccount.data.GLAccountData;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.enums.DayOfWeekType;
import com.lipalater.loan.dto.loan.enums.NthDayType;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import com.lipalater.loan.dto.product.charge.data.ChargeProductData;
import com.lipalater.loan.dto.product.group.data.ProductGroupData;
import com.lipalater.loan.dto.product.loan.ChargeToGLAccountMapper;
import com.lipalater.loan.dto.product.loan.PaymentTypeToGLAccountMapper;
import com.lipalater.loan.dto.product.loan.data.LoanProductBorrowerCycleVariationData;
import com.lipalater.loan.dto.product.loan.data.LoanProductConfigurableAttributesData;
import com.lipalater.loan.dto.product.loan.data.LoanProductData;
import com.lipalater.loan.dto.product.loan.data.LoanProductGuaranteeData;
import com.lipalater.loan.dto.product.loan.data.LoanProductInterestRecalculationDetailsData;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

@Service
@RequiredArgsConstructor
public class LoanProductReaServiceImpl {

  private final LoanProductRepository loanProductRepository;
  private final CurrencyRepository currencyRepository;
  private final ProductToGLAccountMappingRepository productToGLAccountMappingRepository;

  @Transactional
  public LoanProductData retrieveLoanProduct(Long loanProductId) {
    LoanProduct loanProduct = loanProductRepository.find(loanProductId)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN_PRODUCT, loanProductId));
    CurrencyDto currency = currencyRepository.findByCode(loanProduct.getCurrency().getCode())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CURRENCY,
            loanProduct.getCurrency().getCode()))
        .toData(loanProduct.getCurrency().getDigitsAfterDecimal(),
            loanProduct.getCurrency().getInMultiplesOf());

    LoanProductInterestRecalculationDetailsData loanProductInterestRecalculationDetailsData = getLoanProductInterestRecalculationDetailsData(
        loanProduct);
    List<ChargeProductData> chargeProductData = this.getChargeProductData(
        loanProduct.getCharges(), currency);
    Set<LoanProductBorrowerCycleVariationData> principalVariationsForBorrowerCycle = new HashSet<>();
    Set<LoanProductBorrowerCycleVariationData> interestRateVariationsForBorrowerCycle = new HashSet<>();
    Set<LoanProductBorrowerCycleVariationData> numberOfRepaymentVariationsForBorrowerCycle = new HashSet<>();
    Set<LoanProductBorrowerCycleVariations> borrowerCycleVariations = loanProduct.getBorrowerCycleVariations();
    if (!CollectionUtils.isEmpty(borrowerCycleVariations)) {
      for (LoanProductBorrowerCycleVariations borrowerCycleVariation : borrowerCycleVariations) {
        if (borrowerCycleVariation.getParamType().isParamTypePrincipal()) {
          principalVariationsForBorrowerCycle.add(borrowerCycleVariation.toData());
        }
        if (borrowerCycleVariation.getParamType().isParamTypeInterestRate()) {
          interestRateVariationsForBorrowerCycle.add(borrowerCycleVariation.toData());
        }
        if (borrowerCycleVariation.getParamType().isParamTypeRepayment()) {
          numberOfRepaymentVariationsForBorrowerCycle.add(borrowerCycleVariation.toData());
        }
      }
    }
    ProductGroup productGroup = loanProduct.getProductGroup();
    ProductGroupData productGroupData = productGroup == null ? null : productGroup.toData();
    Fund fund = loanProduct.getFund();
    Long fundId = fund == null ? null : fund.getId();
    String fundName = fund == null ? null : fund.getName();
    LoanProductRelatedDetail loanProductRelatedDetail = loanProduct.getLoanProductRelatedDetail();
    loanProductRelatedDetail = loanProductRelatedDetail == null ? new LoanProductRelatedDetail()
        : loanProductRelatedDetail;
    LoanProductFloatingRates floatingRates = loanProduct.getFloatingRates();
    LoanProductGuaranteeDetails loanProductGuaranteeDetails = loanProduct.getLoanProductGuaranteeDetails();
    LoanProductGuaranteeData loanProductGuaranteeData =
        loanProductGuaranteeDetails != null ? loanProductGuaranteeDetails.toData() : null;
    LoanProductConfigurableAttributes loanConfigurableAttributes = loanProduct.getLoanConfigurableAttributes();
    LoanProductConfigurableAttributesData loanProductConfigurableAttributesData =
        loanConfigurableAttributes != null ? loanConfigurableAttributes.toData() : null;
    LoanProductVariableInstallmentConfig variableInstallmentConfig = loanProduct.getVariableInstallmentConfig();

    return new LoanProductData(loanProduct.getId(), loanProduct.getName(),
        loanProduct.getShortName(), loanProduct.getDescription(),
        productGroupData, fundId, fundName, loanProduct.isIncludeInBorrowerCycle(),
        loanProduct.isUseBorrowerCycle(), loanProduct.getStartDate(), loanProduct.getCloseDate(),
        loanProduct.fetchStatus(), loanProduct.getExternalId(), currency,
        loanProduct.getPrincipal(), loanProduct.getMinPrincipal(), loanProduct.getMaxPrincipal(),
        loanProduct.getNumberOfRepayments(), loanProduct.getMinNumberOfRepayments(),
        loanProduct.getMaxNumberOfRepayments(),
        loanProductRelatedDetail.getRepayEvery(),
        loanProductRelatedDetail.getRepaymentPeriodFrequencyType(),
        loanProduct.getNominalInterestRatePerPeriod(),
        loanProduct.getMinNominalInterestRatePerPeriod(),
        loanProduct.getMaxNominalInterestRatePerPeriod(),
        loanProductRelatedDetail.getInterestPeriodFrequencyType(),
        loanProductRelatedDetail.getAnnualNominalInterestRate(),
        loanProduct.isLinkedToFloatingInterestRate(),
        floatingRates != null ? floatingRates.getFloatingRate().getId() : null,
        floatingRates != null ? floatingRates.getFloatingRate().getName() : null,
        floatingRates != null ? floatingRates.getInterestRateDifferential() : null,
        floatingRates != null ? floatingRates.getMinDifferentialLendingRate() : null,
        floatingRates != null ? floatingRates.getDefaultDifferentialLendingRate() : null,
        floatingRates != null ? floatingRates.getMaxDifferentialLendingRate() : null,
        floatingRates != null ? floatingRates.isFloatingInterestRateCalculationAllowed() : false,
        loanProduct.getAllowVariableInstallments(),
        variableInstallmentConfig != null ? variableInstallmentConfig.getMinimumGap() : null,
        variableInstallmentConfig != null ? variableInstallmentConfig.getMaximumGap() : null,
        loanProductRelatedDetail.getAmortizationType(),
        loanProductRelatedDetail.getInterestType(),
        loanProductRelatedDetail.getInterestCalculationPeriodType(),
        loanProductRelatedDetail.isAllowPartialPeriodInterestCalculation(),
        loanProductRelatedDetail.getInArrearsTolerance(),
        loanProduct.getTransactionProcessingStrategy(),
        loanProductRelatedDetail.getGraceOnPrincipalPayment(),
        loanProductRelatedDetail.getRecurringMoratoriumOnPrincipalPeriods(),
        loanProductRelatedDetail.getGraceOnInterestPayment(),
        loanProductRelatedDetail.getGraceOnInterestCharged(),
        loanProductRelatedDetail.getGraceOnArrearsAgeing(),
        loanProduct.getOverdueDaysForNPA(),
        loanProductRelatedDetail.getDaysInMonthType(),
        loanProductRelatedDetail.getDaysInYearType(),
        loanProductRelatedDetail.isInterestRecalculationEnabled(),
        loanProductInterestRecalculationDetailsData,
        loanProduct.getMinimumDaysBetweenDisbursalAndFirstRepayment(),
        loanProduct.getCanDefineInstallmentAmount(),
        loanProduct.getInstallmentAmountInMultiplesOf(),
        chargeProductData, principalVariationsForBorrowerCycle,
        interestRateVariationsForBorrowerCycle, numberOfRepaymentVariationsForBorrowerCycle,
        loanProduct.getAccountingRule(), loanProduct.isUseBorrowerCycle(),
        getAccountingMappings(loanProductId), getPaymentChannelToFundSourceMappings(loanProductId),
        getFeeToIncomeAccountMappings(loanProductId),
        getPenaltyToIncomeAccountMappings(loanProductId), false, null,
        loanProduct.isMultiDisburseLoan(), loanProduct.maxTrancheCount(),
        loanProduct.outstandingLoanBalance()
        , loanProduct.isDisallowExpectedDisbursements(),
        loanProduct.isAllowApprovedDisbursedAmountsOverApplied(),
        loanProduct.getOverAppliedCalculationType(), loanProduct.getOverAppliedNumber(),
        loanProduct.getPrincipalThresholdForLastInstallment(), loanProduct.getHoldGuaranteeFunds(),
        loanProductGuaranteeData,
        loanProduct.getAccountMovesOutOfNPAOnlyOnArrearsCompletion(),
        loanProductConfigurableAttributesData,
        loanProduct.getSyncExpectedWithDisbursementDate(),
        loanProduct.isEqualAmortization(), loanProduct.getFixedPrincipalPercentagePerInstallment()
    );
  }

  private Map<String, GLAccountData> getAccountingMappings(Long loanProductId) {
    Map<String, GLAccountData> accountingMappings = new HashMap<>();
    List<ProductToGLAccountMapping> assetProductToGLAccountMappings = productToGLAccountMappingRepository.findAllByGlAccountTypeAndProductIdAndProductType(
        GLAccountType.ASSET, loanProductId, PortfolioProductType.LOAN);
    if (!CollectionUtils.isEmpty(assetProductToGLAccountMappings)) {
      assetProductToGLAccountMappings.forEach(
          productToGLAccountMapping -> {
            if (productToGLAccountMapping.getFinancialAccountType()
                == AccrualAccountsForLoan.FUND_SOURCE.getValue()) {
              accountingMappings.put("fundSourceAccount",
                  toData(productToGLAccountMapping.getGlAccount()));
            }
            if (productToGLAccountMapping.getFinancialAccountType()
                == AccrualAccountsForLoan.LOAN_PORTFOLIO.getValue()) {
              accountingMappings.put("loanPortfolioAccount",
                  toData(productToGLAccountMapping.getGlAccount()));
            }
            if (productToGLAccountMapping.getFinancialAccountType()
                == AccrualAccountsForLoan.TRANSFERS_SUSPENSE.getValue()) {
              accountingMappings.put("transfersInSuspenseAccount",
                  toData(productToGLAccountMapping.getGlAccount()));
            }
            if (productToGLAccountMapping.getFinancialAccountType()
                == AccrualAccountsForLoan.INTEREST_RECEIVABLE.getValue()) {
              accountingMappings.put("interestReceivableAccount",
                  toData(productToGLAccountMapping.getGlAccount()));
            }
            if (productToGLAccountMapping.getFinancialAccountType()
                == AccrualAccountsForLoan.FEES_RECEIVABLE.getValue()) {
              accountingMappings.put("feesReceivableAccount",
                  toData(productToGLAccountMapping.getGlAccount()));
            }
            if (productToGLAccountMapping.getFinancialAccountType()
                == AccrualAccountsForLoan.PENALTIES_RECEIVABLE.getValue()) {
              accountingMappings.put("penaltiesReceivableAccount",
                  toData(productToGLAccountMapping.getGlAccount()));
            }
          }
      );
    }
    assetProductToGLAccountMappings = productToGLAccountMappingRepository.findAllByGlAccountTypeAndProductIdAndProductType(
        GLAccountType.INCOME, loanProductId, PortfolioProductType.LOAN);
    if (!CollectionUtils.isEmpty(assetProductToGLAccountMappings)) {
      assetProductToGLAccountMappings.forEach(
          productToGLAccountMapping -> {
            if (productToGLAccountMapping.getFinancialAccountType()
                == AccrualAccountsForLoan.INTEREST_ON_LOANS.getValue()) {
              accountingMappings.put("interestOnLoanAccount",
                  toData(productToGLAccountMapping.getGlAccount()));
            }
            if (productToGLAccountMapping.getFinancialAccountType()
                == AccrualAccountsForLoan.INCOME_FROM_FEES.getValue()) {
              accountingMappings.put("incomeFromFeeAccount",
                  toData(productToGLAccountMapping.getGlAccount()));
            }
            if (productToGLAccountMapping.getFinancialAccountType()
                == AccrualAccountsForLoan.INCOME_FROM_PENALTIES.getValue()) {
              accountingMappings.put("incomeFromPenaltyAccount",
                  toData(productToGLAccountMapping.getGlAccount()));
            }
            if (productToGLAccountMapping.getFinancialAccountType()
                == AccrualAccountsForLoan.INCOME_FROM_RECOVERY.getValue()) {
              accountingMappings.put("incomeFromRecoveryAccount",
                  toData(productToGLAccountMapping.getGlAccount()));
            }
          }
      );
    }
    assetProductToGLAccountMappings = productToGLAccountMappingRepository.findAllByGlAccountTypeAndProductIdAndProductType(
        GLAccountType.EXPENSE, loanProductId, PortfolioProductType.LOAN);
    if (!CollectionUtils.isEmpty(assetProductToGLAccountMappings)) {
      assetProductToGLAccountMappings.forEach(
          productToGLAccountMapping -> {
            if (productToGLAccountMapping.getFinancialAccountType()
                == AccrualAccountsForLoan.LOSSES_WRITTEN_OFF.getValue()) {
              accountingMappings.put("writeOffAccount",
                  toData(productToGLAccountMapping.getGlAccount()));
            }
            if (productToGLAccountMapping.getFinancialAccountType()
                == AccrualAccountsForLoan.GOODWILL_CREDIT.getValue()) {
              accountingMappings.put("goodwillCreditAccount",
                  toData(productToGLAccountMapping.getGlAccount()));
            }
          }
      );
    }
    assetProductToGLAccountMappings = productToGLAccountMappingRepository.findAllByGlAccountTypeAndProductIdAndProductType(
        GLAccountType.LIABILITY, loanProductId, PortfolioProductType.LOAN);
    if (!CollectionUtils.isEmpty(assetProductToGLAccountMappings)) {
      assetProductToGLAccountMappings.forEach(
          productToGLAccountMapping -> {
            if (productToGLAccountMapping.getFinancialAccountType()
                == AccrualAccountsForLoan.OVERPAYMENT.getValue()) {
              accountingMappings.put("overpaymentLiabilityAccount",
                  toData(productToGLAccountMapping.getGlAccount()));
            }
          }
      );
    }
    return accountingMappings;
  }


  private GLAccountData toData(GLAccount glAccount) {
    return new GLAccountData(glAccount.getId(), glAccount.getName(), null, glAccount.getGlCode()
        , null, null, null, null, null, null, null);
  }

  private List<PaymentTypeToGLAccountMapper> getPaymentChannelToFundSourceMappings(
      Long loanProductId) {
    List<ProductToGLAccountMapping> productToGLAccountMappings = productToGLAccountMappingRepository.findByProductId(
        loanProductId, PortfolioProductType.LOAN.name(),
        CashAccountsForLoan.FUND_SOURCE.getValue());
    if (CollectionUtils.isEmpty(productToGLAccountMappings)) {
      return Collections.emptyList();
    }
    return productToGLAccountMappings.stream().filter(
            accountMapping -> accountMapping.getPaymentType() != null)
        .map(coreProductToFinAccountMapping -> {
          PaymentTypeToGLAccountMapper paymentTypeToGLAccountMapper = new PaymentTypeToGLAccountMapper();
          paymentTypeToGLAccountMapper.setPaymentTypeId(
              coreProductToFinAccountMapping.getPaymentType().getId());
          paymentTypeToGLAccountMapper.setFundSourceAccountId(
              coreProductToFinAccountMapping.getGlAccount().getId());
          return paymentTypeToGLAccountMapper;
        }).toList();
  }

  private List<ChargeToGLAccountMapper> getFeeToIncomeAccountMappings(Long loanProductId) {
    List<ProductToGLAccountMapping> coreProductToFinAccountMappings = productToGLAccountMappingRepository.findByProductId(
        loanProductId, PortfolioProductType.LOAN.name(),
        CashAccountsForLoan.INCOME_FROM_FEES.getValue());
    if (CollectionUtils.isEmpty(coreProductToFinAccountMappings)) {
      return Collections.emptyList();
    }
    return coreProductToFinAccountMappings.stream()
        .filter(accountMapping -> accountMapping.getCharge() != null)
        .map(coreProductToFinAccountMapping -> {
          ChargeToGLAccountMapper chargeToGLAccountMapper = new ChargeToGLAccountMapper();
          chargeToGLAccountMapper.setChargeId(coreProductToFinAccountMapping.getCharge().getId());
          chargeToGLAccountMapper.setIncomeAccountId(
              coreProductToFinAccountMapping.getGlAccount().getId());
          return chargeToGLAccountMapper;
        }).toList();
  }

  private List<ChargeToGLAccountMapper> getPenaltyToIncomeAccountMappings(Long loanProductId) {
    List<ProductToGLAccountMapping> coreProductToFinAccountMappings = productToGLAccountMappingRepository.findByProductId(
        loanProductId, PortfolioProductType.LOAN.name(),
        CashAccountsForLoan.INCOME_FROM_PENALTIES.getValue());
    if (CollectionUtils.isEmpty(coreProductToFinAccountMappings)) {
      return Collections.emptyList();
    }
    return coreProductToFinAccountMappings.stream()
        .filter(accountMapping -> accountMapping.getCharge() != null)
        .map(coreProductToFinAccountMapping -> {
          ChargeToGLAccountMapper chargeToGLAccountMapper = new ChargeToGLAccountMapper();
          chargeToGLAccountMapper.setChargeId(coreProductToFinAccountMapping.getCharge().getId());
          chargeToGLAccountMapper.setIncomeAccountId(
              coreProductToFinAccountMapping.getGlAccount().getId());
          return chargeToGLAccountMapper;
        }).toList();
  }


  private List<ChargeProductData> getChargeProductData(List<ChargeProduct> charges,
      CurrencyDto currency) {
    if (CollectionUtils.isEmpty(charges)) {
      return Collections.emptyList();
    }
    return charges.stream()
        .map(chargeProduct -> new ChargeProductData(chargeProduct.getId(), chargeProduct.getName(),
            chargeProduct.isActive(), chargeProduct.isPenalty(),
            chargeProduct.isEnableFreeWithdrawal(),
            chargeProduct.getFreeWithdrawalFrequency(),
            chargeProduct.getRestartFrequency(),
            chargeProduct.getRestartFrequencyEnum(),
            chargeProduct.isEnablePaymentType(),
            chargeProduct.getPaymentType() != null ? chargeProduct.getPaymentType().toData() : null,
            currency, chargeProduct.getAmount(), chargeProduct.getChargeTimeType(),
            chargeProduct.getChargeAppliesTo(), chargeProduct.getChargeCalculationType(),
            chargeProduct.getChargePaymentMode(), chargeProduct.getFeeOnMonthDay(),
            chargeProduct.getFeeInterval(), chargeProduct.getMinCap(),
            chargeProduct.getMaxCap(), PeriodFrequencyType.fromInt(chargeProduct.getFeeFrequency()),
            chargeProduct.getAccount() != null ? chargeProduct.getAccount().toData() : null,
            chargeProduct.getTaxGroup() != null ? chargeProduct.getTaxGroup().toData() : null))
        .toList();
  }

  private LoanProductInterestRecalculationDetailsData getLoanProductInterestRecalculationDetailsData(
      LoanProduct loanProduct) {
    LoanProductInterestRecalculationDetails loanProductInterestRecalculationDetails = loanProduct.getLoanProductInterestRecalculationDetails();
    if (loanProductInterestRecalculationDetails == null) {
      return null;
    }
    return new LoanProductInterestRecalculationDetailsData(
        loanProductInterestRecalculationDetails.getId(),
        loanProduct.getId(),
        loanProductInterestRecalculationDetails.getInterestRecalculationCompoundingMethod(),
        loanProductInterestRecalculationDetails.getRescheduleStrategyMethod(),
        loanProductInterestRecalculationDetails.getRestFrequencyType(),
        loanProductInterestRecalculationDetails.getRestInterval(),
        NthDayType.fromInt(loanProductInterestRecalculationDetails.getRestFrequencyNthDay()),
        DayOfWeekType.fromInt(loanProductInterestRecalculationDetails.getRestFrequencyWeekday()),
        loanProductInterestRecalculationDetails.getRestFrequencyOnDay(),
        loanProductInterestRecalculationDetails.getCompoundingFrequencyType(),
        loanProductInterestRecalculationDetails.getCompoundingInterval(),
        NthDayType.fromInt(loanProductInterestRecalculationDetails.getCompoundingFrequencyNthDay()),
        DayOfWeekType.fromInt(
            loanProductInterestRecalculationDetails.getCompoundingFrequencyWeekday()),
        loanProductInterestRecalculationDetails.getCompoundingFrequencyOnDay(),
        loanProductInterestRecalculationDetails.isArrearsBasedOnOriginalSchedule(),
        loanProductInterestRecalculationDetails.getIsCompoundingToBePostedAsTransaction(),
        loanProductInterestRecalculationDetails.getPreClosureInterestCalculationStrategy(),
        loanProductInterestRecalculationDetails.getAllowCompoundingOnEod());
  }

}
