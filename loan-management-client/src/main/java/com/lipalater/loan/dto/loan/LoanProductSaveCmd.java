package com.lipalater.loan.dto.loan;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class LoanProductSaveCmd implements Serializable {

    @Serial
    private static final long serialVersionUID = -6690582213599349595L;

    private Integer id;

    private String name;

    private String shortName;

    private String description;

    private Integer productGroupId;

    private Integer fundId;

    private String currencyCode;

    private Integer digitsAfterDecimal;

    private Integer inMultiplesOf;

    private Integer installmentAmountInMultiplesOf;

    private BigDecimal principal;

    private BigDecimal minPrincipal;

    private BigDecimal maxPrincipal;

    private Integer numberOfRepayments;

    private Integer minNumberOfRepayments;

    private Integer maxNumberOfRepayments;

    private Integer repaymentEvery;

    private String frequencyType;

    private Boolean isLinkedToFloatingInterestRates;

    private BigDecimal interestRatePerPeriod;

    private BigDecimal minInterestRatePerPeriod;

    private BigDecimal maxInterestRatePerPeriod;

    private String interestRateFrequencyType;

    private Integer floatingRatesId;

    private BigDecimal interestRateDifferential;

    private BigDecimal minDifferentialLendingRate;

    private BigDecimal maxDifferentialLendingRate;

    private BigDecimal defaultDifferentialLendingRate;

    private Boolean isFloatingInterestRateCalculationAllowed;

    private Integer repayPrincipalEvery;

    private Integer repayInterestEvery;

    private Integer firstRepaymentOffsetPeriod;

    private Boolean allowVariableInstallments;

    private Integer minimumGap;

    private Integer maximumGap;

    private Integer graceOnPrincipalPayment;

    private Integer graceOnInterestPayment;

    private Integer graceOnInterestCharged;

    private Boolean graceOnPrincipalAndInterestPayment;

    private Boolean graceOnArrearsAgeing;

    private Boolean canUseForTopUp;

    private String interestType;

    private Boolean isInterestRecalculationEnabled;

    private Boolean allowPartialPeriodInterestCalculation;

    private Boolean recalculateInterestOnArrears;

    private String interestRecalculationCompoundingMethod;

    private String rescheduleStrategyMethod;

    private String recalculationRestFrequencyType;

    private String preClosureInterestCalculationStrategy;

    private Boolean inDuplum;

    private String amortizationType;

    private String interestCalculationPeriodType;

    private String daysInYearType;

    private String daysInMonthType;

    private String transactionProcessingStrategyId;

    private Boolean includeInBorrowerCycle;

    private BigDecimal mandatoryGuarantee;

    private BigDecimal minimumGuaranteeFromOwnFunds;

    private BigDecimal minimumGuaranteeFromGuarantor;

    private Boolean splitInterestAmongGuarantors;

    private Boolean canAutoAllocateOverpayments;

    private Boolean autoDisburse;

    private Integer paymentTypeId;

    private String checkNumber;

    private String receiptNumber;

    private Integer restrictSavingsProductId;

    private Boolean requiresLinkedSavingsAccount;

    private Boolean requiresMandatorySavings;

    private String mandatorySavingsMethod;

    private BigDecimal mandatorySavingsPercentage;

    private String accountingRule;

    private Integer fundSourceAccountId;

    private Integer loanPortfolioAccountId;

    private Integer transfersInSuspenseAccountId;

    private Integer interestOnLoanAccountId;

    private Integer incomeFromFeeAccountId;

    private Integer incomeFromPenaltyAccountId;

    private Integer incomeFromRecoveryAccountId;

    private Integer writeOffAccountId;

    private Integer overpaymentLiabilityAccountId;

    private Integer receivableInterestAccountId;

    private Integer receivableFeeAccountId;

    private Integer receivablePenaltyAccountId;

    private Integer interestWriteOffAccountId;

    private Integer feeWriteOffAccountId;

    private Integer penaltyWriteOffAccountId;

    private Integer suspendedInterestIncomeAccountId;

    private String status;
}
