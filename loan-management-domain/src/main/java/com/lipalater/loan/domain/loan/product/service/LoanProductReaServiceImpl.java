package com.lipalater.loan.domain.loan.product.service;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.product.model.LoanProductBorrowerCycleVariations;
import com.lipalater.loan.domain.loan.product.model.LoanProductInterestRecalculationDetails;
import com.lipalater.loan.domain.loan.product.model.LoanProductRelatedDetail;
import com.lipalater.loan.domain.loan.product.repository.LoanProductRepository;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.enums.DayOfWeekType;
import com.lipalater.loan.dto.loan.enums.NthDayType;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import com.lipalater.loan.dto.product.charge.data.ChargeProductData;
import com.lipalater.loan.dto.product.loan.data.LoanProductBorrowerCycleVariationData;
import com.lipalater.loan.dto.product.loan.data.LoanProductData;
import com.lipalater.loan.dto.product.loan.data.LoanProductInterestRecalculationDetailsData;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

@Service
@RequiredArgsConstructor
public class LoanProductReaServiceImpl {

  private final LoanProductRepository loanProductRepository;
  private final CurrencyRepository currencyRepository;


  public LoanProductData retrieveLoanProduct(Long loanProductId) {
    LoanProduct loanProduct = loanProductRepository.find(loanProductId)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN_PRODUCT, loanProductId));
    CurrencyDto currency = currencyRepository.findByCode(loanProduct.getCurrency().getCode())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CURRENCY,
            loanProduct.getCurrency().getCode()))
        .toData(loanProduct.getCurrency().getDigitsAfterDecimal(),
            loanProduct.getCurrency().getInMultiplesOf());
    LoanProductRelatedDetail loanProductRelatedDetail = loanProduct.getLoanProductRelatedDetail();
    LoanProductInterestRecalculationDetailsData loanProductInterestRecalculationDetailsData = getLoanProductInterestRecalculationDetailsData(
        loanProduct);
    Collection<ChargeProductData> chargeProductData = this.getChargeProductData(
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

    return new LoanProductData(loanProduct.getId(), loanProduct.getName(),
        loanProduct.getShortName(), loanProduct.getDescription(), loanProduct.getFund().getId(),
        loanProduct.getFund().getName(), loanProduct.isIncludeInBorrowerCycle(),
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
        loanProduct.getFloatingRates().getFloatingRate().getId(),
        loanProduct.getFloatingRates().getFloatingRate().getName(),
        loanProduct.getFloatingRates().getInterestRateDifferential(),
        loanProduct.getFloatingRates().getMinDifferentialLendingRate(),
        loanProduct.getFloatingRates().getDefaultDifferentialLendingRate(),
        loanProduct.getFloatingRates().getMaxDifferentialLendingRate(),
        loanProduct.getFloatingRates().isFloatingInterestRateCalculationAllowed(),
        loanProduct.getAllowVariableInstallments(),
        loanProduct.getVariableInstallmentConfig().getMinimumGap(),
        loanProduct.getVariableInstallmentConfig().getMaximumGap(),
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
        loanProduct.getAccountingRule(), loanProduct.isUseBorrowerCycle(), null, null,
        null, null, false, null, null, null, null
        , null, null, null, null, null, null, null,
        null, null, loanProduct.getSyncExpectedWithDisbursementDate(),
        loanProduct.isEqualAmortization(), null
    );
  }

  private Collection<ChargeProductData> getChargeProductData(List<ChargeProduct> charges,
      CurrencyDto currency) {
    return charges.stream()
        .map(chargeProduct -> new ChargeProductData(chargeProduct.getId(), chargeProduct.getName(),
            chargeProduct.isActive(), chargeProduct.isPenalty(),
            chargeProduct.isEnableFreeWithdrawal(),
            chargeProduct.getFreeWithdrawalFrequency(),
            chargeProduct.getRestartFrequency(),
            chargeProduct.getRestartFrequencyEnum(),
            chargeProduct.isEnablePaymentType(),
            chargeProduct.getPaymentType().toData(),
            currency,
            chargeProduct.getAmount(), chargeProduct.getChargeTimeType(),
            chargeProduct.getChargeAppliesTo(), chargeProduct.getChargeCalculationType(),
            chargeProduct.getChargePaymentMode(), chargeProduct.getFeeOnMonthDay(),
            chargeProduct.getFeeInterval(), chargeProduct.getMinCap(),
            chargeProduct.getMaxCap(), PeriodFrequencyType.fromInt(chargeProduct.getFeeFrequency()),
            chargeProduct.getAccount().toData(), chargeProduct.getTaxGroup().toData())).toList();
  }

  private LoanProductInterestRecalculationDetailsData getLoanProductInterestRecalculationDetailsData(
      LoanProduct loanProduct) {
    LoanProductInterestRecalculationDetails loanProductInterestRecalculationDetails = loanProduct.getLoanProductInterestRecalculationDetails();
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
