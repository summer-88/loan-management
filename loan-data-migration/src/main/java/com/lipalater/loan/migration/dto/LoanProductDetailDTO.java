package com.lipalater.loan.migration.dto;

import java.util.List;

public class LoanProductDetailDTO {

    /**
     * id : 9
     * name : Lipa Later 0% loans
     * shortName : LL0%
     * description : Lipa later Loans
     * fundId : 1
     * fundName : default loanfund
     * includeInBorrowerCycle : true
     * useBorrowerCycle : false
     * status : loanProduct.active
     * productGroup : {"id":359,"name":"Individual Loan","hierarchy":".359.","type":"LOAN"}
     * currency : {"code":"KES","name":"Kenyan Shilling","decimalPlaces":2,"inMultiplesOf":1,"displaySymbol":"KSh","nameCode":"currency.KES","displayLabel":"Kenyan Shilling (KSh)"}
     * principal : 40000.0
     * minPrincipal : 5000.0
     * maxPrincipal : 500000.0
     * numberOfRepayments : 6
     * minNumberOfRepayments : 1
     * maxNumberOfRepayments : 15
     * repaymentEvery : 1
     * repaymentFrequencyType : {"id":2,"code":"repaymentFrequency.periodFrequencyType.months","value":"Months"}
     * interestRatePerPeriod : 0.0
     * minInterestRatePerPeriod : 0.0
     * maxInterestRatePerPeriod : 0.0
     * interestRateFrequencyType : {"id":2,"code":"interestRateFrequency.periodFrequencyType.months","value":"Per month"}
     * annualInterestRate : 0.0
     * isLinkedToFloatingInterestRates : false
     * isFloatingInterestRateCalculationAllowed : false
     * allowVariableInstallments : true
     * minimumGap : 1
     * maximumGap : 60
     * amortizationType : {"id":1,"code":"amortizationType.equal.installments","value":"Equal installments"}
     * interestType : {"id":1,"code":"interestType.flat","value":"Flat"}
     * interestCalculationPeriodType : {"id":0,"code":"interestCalculationPeriodType.daily","value":"Daily"}
     * allowPartialPeriodInterestCalcualtion : false
     * inArrearsTolerance : 0
     * transactionProcessingStrategyId : 1
     * transactionProcessingStrategyName : Penalties, Fees, Interest, Principal order
     * overdueDaysForNPA : 90
     * daysInMonthType : {"id":1,"code":"DaysInMonthType.actual","value":"Actual"}
     * daysInYearType : {"id":1,"code":"DaysInYearType.actual","value":"Actual"}
     * isInterestRecalculationEnabled : false
     * minimumDaysBetweenDisbursalAndFirstRepayment : 1
     * canDefineInstallmentAmount : false
     * installmentAmountInMultiplesOf : 1
     * reverseOverdueDaysNPAInterest : false
     * canAutoAllocateOverpayments : false
     * inDuplum : false
     * autoDisburse : false
     * requiresMandatorySavings : false
     * requiresLinkedSavingsAccount : false
     * checkNumber :
     * receiptNumber :
     * charges : [{"id":24,"name":"Late Payment Penalty - Overdue Installment Fee","active":true,"penalty":true,"allowOverride":true,"currency":{"code":"KES","name":"Kenyan Shilling","decimalPlaces":0,"displaySymbol":"KSh","nameCode":"currency.KES","displayLabel":"Kenyan Shilling (KSh)"},"amount":1500,"chargeTimeType":{"id":9,"code":"chargeTimeType.overdueInstallment","value":"Overdue Fees"},"chargeAppliesTo":{"id":1,"code":"chargeAppliesTo.loan","value":"Loan"},"chargeCalculationType":{"id":1,"code":"chargeCalculationType.flat","value":"Flat"},"chargePaymentMode":{"id":0,"code":"chargepaymentmode.regular","value":"Regular"}}]
     * principalVariationsForBorrowerCycle : []
     * interestRateVariationsForBorrowerCycle : []
     * numberOfRepaymentVariationsForBorrowerCycle : []
     * accountingRule : {"id":3,"code":"accountingRuleType.accrual.periodic","value":"ACCRUAL PERIODIC"}
     * canUseForTopup : true
     * accountingMappings : {"fundSourceAccount":{"id":50,"name":"CBA KES 7743830059","glCode":"303212"},"loanPortfolioAccount":{"id":76,"name":"Lipa Later Loans","glCode":"302240"},"transfersInSuspenseAccount":{"id":4,"name":"Asset Transfer Control","glCode":"10003"},"receivableInterestAccount":{"id":81,"name":"Interest Receivable - Lipa Later Loans","glCode":"302513"},"receivableFeeAccount":{"id":87,"name":"Fees Receivable  - Lipa Later Loans","glCode":"302533"},"receivablePenaltyAccount":{"id":92,"name":"Penalties & charges Receivable  - Lipa Later Loans","glCode":"302524"},"interestOnLoanAccount":{"id":215,"name":"Interest on Lipa Later Loans","glCode":"102130"},"incomeFromFeeAccount":{"id":219,"name":"Application Fees - Business","glCode":"104110"},"incomeFromPenaltyAccount":{"id":228,"name":"Penalties & charges","glCode":"104180"},"incomeFromRecoveryAccount":{"id":30,"name":"Bad Debt Recovered","glCode":"104201"},"writeOffAccount":{"id":97,"name":"Bad Debts ","glCode":"204201"},"interestWriteOffAccount":{"id":97,"name":"Bad Debts ","glCode":"204201"},"overpaymentLiabilityAccount":{"id":207,"name":"Client Overpayment","glCode":"401212"},"suspendedInterestIncomeAccountId":{"id":1,"name":"Suspended Interest Income","glCode":"20002"},"suspendedFeeIncomeAccountId":{"id":1,"name":"Suspended Interest Income","glCode":"20002"},"suspendedPenaltyIncomeAccountId":{"id":1,"name":"Suspended Interest Income","glCode":"20002"},"feeWriteOffAccount":{"id":97,"name":"Bad Debts ","glCode":"204201"},"penaltyWriteOffAccount":{"id":97,"name":"Bad Debts ","glCode":"204201"}}
     * paymentChannelToFundSourceMappings : [{"paymentType":{"id":218,"name":"Bank Transfer","deleted":false},"fundSourceAccount":{"id":50,"name":"CBA KES 7743830059","glCode":"303212"}},{"paymentType":{"id":219,"name":"Cash","deleted":false},"fundSourceAccount":{"id":50,"name":"CBA KES 7743830059","glCode":"303212"}},{"paymentType":{"id":220,"name":"Credit ","deleted":false},"fundSourceAccount":{"id":50,"name":"CBA KES 7743830059","glCode":"303212"}},{"paymentType":{"id":221,"name":"Popote","deleted":false},"fundSourceAccount":{"id":40,"name":"Popote Wallet","glCode":"303106"}},{"paymentType":{"id":222,"name":"Payroll","deleted":false},"fundSourceAccount":{"id":42,"name":"CBA KES 7743830017","glCode":"303201"}}]
     * feeToIncomeAccountMappings : [{"charge":{"id":1,"name":"Lipa Later Facilitation Fee","active":false,"penalty":false,"allowOverride":false},"incomeAccount":{"id":221,"name":"Facilitation Fees","glCode":"104130"}},{"charge":{"id":2,"name":"Lipa Later Processing Fee","active":false,"penalty":false,"allowOverride":false},"incomeAccount":{"id":222,"name":"Processing Fees","glCode":"104140"}},{"charge":{"id":3,"name":"Lipa Later Insurance Fee","active":false,"penalty":false,"allowOverride":false},"incomeAccount":{"id":223,"name":"Insurance Fees","glCode":"104150"}}]
     * penaltyToIncomeAccountMappings : [{"charge":{"id":18,"name":"Late Payment Penalty","active":false,"penalty":true,"allowOverride":false},"incomeAccount":{"id":228,"name":"Penalties & charges","glCode":"104180"}}]
     * multiDisburseLoan : false
     * maxTrancheCount : 0
     * principalThresholdForLastInstallment : 0.0
     * creditChecks : []
     * holdGuaranteeFunds : false
     * accountMovesOutOfNPAOnlyOnArrearsCompletion : false
     * allowAttributeOverrides : {"amortizationType":false,"interestType":false,"transactionProcessingStrategyId":false,"interestCalculationPeriodType":false,"repaymentEvery":true,"graceOnPrincipalAndInterestPayment":true,"graceOnArrearsAgeing":false,"standingInstruction":false,"allowAdditionalCharges":true,"multipleBalloonRepayments":false}
     * syncExpectedWithDisbursementDate : false
     * feeReceivableToIncomeAccountMappings : [{"charge":{"id":1,"name":"Lipa Later Facilitation Fee","active":false,"penalty":false,"allowOverride":false},"incomeAccount":{"id":87,"name":"Fees Receivable  - Lipa Later Loans","glCode":"302533"}},{"charge":{"id":2,"name":"Lipa Later Processing Fee","active":false,"penalty":false,"allowOverride":false},"incomeAccount":{"id":87,"name":"Fees Receivable  - Lipa Later Loans","glCode":"302533"}},{"charge":{"id":3,"name":"Lipa Later Insurance Fee","active":false,"penalty":false,"allowOverride":false},"incomeAccount":{"id":87,"name":"Fees Receivable  - Lipa Later Loans","glCode":"302533"}}]
     * penaltyReceivableToIncomeAccountMappings : [{"charge":{"id":18,"name":"Late Payment Penalty","active":false,"penalty":true,"allowOverride":false},"incomeAccount":{"id":92,"name":"Penalties & charges Receivable  - Lipa Later Loans","glCode":"302524"}}]
     * repayPrincipalEvery : 1
     * repayInterestEvery : 1
     * useRecurrencePattern : false
     * recurrencePatterns : []
     * recalculateInterestOnArrears : false
     * state : {"id":300,"code":"loanProductStatus.active","value":"Active","closed":false,"active":true}
     */

    private int id;
    private String name;
    private String shortName;
    private String description;
    private int fundId;
    private String fundName;
    private boolean includeInBorrowerCycle;
    private boolean useBorrowerCycle;
    private String status;
    private ProductGroupBean productGroup;
    private CurrencyBean currency;
    private double principal;
    private double minPrincipal;
    private double maxPrincipal;
    private int numberOfRepayments;
    private int minNumberOfRepayments;
    private int maxNumberOfRepayments;
    private int repaymentEvery;
    private RepaymentFrequencyTypeBean repaymentFrequencyType;
    private double interestRatePerPeriod;
    private double minInterestRatePerPeriod;
    private double maxInterestRatePerPeriod;
    private InterestRateFrequencyTypeBean interestRateFrequencyType;
    private double annualInterestRate;
    private boolean isLinkedToFloatingInterestRates;
    private boolean isFloatingInterestRateCalculationAllowed;
    private boolean allowVariableInstallments;
    private int minimumGap;
    private int maximumGap;
    private AmortizationTypeBean amortizationType;
    private InterestTypeBean interestType;
    private InterestCalculationPeriodTypeBean interestCalculationPeriodType;
    private boolean allowPartialPeriodInterestCalcualtion;
    private int inArrearsTolerance;
    private int transactionProcessingStrategyId;
    private String transactionProcessingStrategyName;
    private int overdueDaysForNPA;
    private DaysInMonthTypeBean daysInMonthType;
    private DaysInYearTypeBean daysInYearType;
    private boolean isInterestRecalculationEnabled;
    private int minimumDaysBetweenDisbursalAndFirstRepayment;
    private boolean canDefineInstallmentAmount;
    private int installmentAmountInMultiplesOf;
    private boolean reverseOverdueDaysNPAInterest;
    private boolean canAutoAllocateOverpayments;
    private boolean inDuplum;
    private boolean autoDisburse;
    private boolean requiresMandatorySavings;
    private boolean requiresLinkedSavingsAccount;
    private String checkNumber;
    private String receiptNumber;
    private AccountingRuleBean accountingRule;
    private boolean canUseForTopup;
    private AccountingMappingsBean accountingMappings;
    private boolean multiDisburseLoan;
    private int maxTrancheCount;
    private double principalThresholdForLastInstallment;
    private boolean holdGuaranteeFunds;
    private boolean accountMovesOutOfNPAOnlyOnArrearsCompletion;
    private AllowAttributeOverridesBean allowAttributeOverrides;
    private boolean syncExpectedWithDisbursementDate;
    private int repayPrincipalEvery;
    private int repayInterestEvery;
    private boolean useRecurrencePattern;
    private boolean recalculateInterestOnArrears;
    private StateBean state;
    private List<ChargesBean> charges;
    private List<?> principalVariationsForBorrowerCycle;
    private List<?> interestRateVariationsForBorrowerCycle;
    private List<?> numberOfRepaymentVariationsForBorrowerCycle;
    private List<PaymentChannelToFundSourceMappingsBean> paymentChannelToFundSourceMappings;
    private List<FeeToIncomeAccountMappingsBean> feeToIncomeAccountMappings;
    private List<PenaltyToIncomeAccountMappingsBean> penaltyToIncomeAccountMappings;
    private List<?> creditChecks;
    private List<FeeReceivableToIncomeAccountMappingsBean> feeReceivableToIncomeAccountMappings;
    private List<PenaltyReceivableToIncomeAccountMappingsBean> penaltyReceivableToIncomeAccountMappings;
    private List<?> recurrencePatterns;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getFundId() {
        return fundId;
    }

    public void setFundId(int fundId) {
        this.fundId = fundId;
    }

    public String getFundName() {
        return fundName;
    }

    public void setFundName(String fundName) {
        this.fundName = fundName;
    }

    public boolean isIncludeInBorrowerCycle() {
        return includeInBorrowerCycle;
    }

    public void setIncludeInBorrowerCycle(boolean includeInBorrowerCycle) {
        this.includeInBorrowerCycle = includeInBorrowerCycle;
    }

    public boolean isUseBorrowerCycle() {
        return useBorrowerCycle;
    }

    public void setUseBorrowerCycle(boolean useBorrowerCycle) {
        this.useBorrowerCycle = useBorrowerCycle;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ProductGroupBean getProductGroup() {
        return productGroup;
    }

    public void setProductGroup(ProductGroupBean productGroup) {
        this.productGroup = productGroup;
    }

    public CurrencyBean getCurrency() {
        return currency;
    }

    public void setCurrency(CurrencyBean currency) {
        this.currency = currency;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getMinPrincipal() {
        return minPrincipal;
    }

    public void setMinPrincipal(double minPrincipal) {
        this.minPrincipal = minPrincipal;
    }

    public double getMaxPrincipal() {
        return maxPrincipal;
    }

    public void setMaxPrincipal(double maxPrincipal) {
        this.maxPrincipal = maxPrincipal;
    }

    public int getNumberOfRepayments() {
        return numberOfRepayments;
    }

    public void setNumberOfRepayments(int numberOfRepayments) {
        this.numberOfRepayments = numberOfRepayments;
    }

    public int getMinNumberOfRepayments() {
        return minNumberOfRepayments;
    }

    public void setMinNumberOfRepayments(int minNumberOfRepayments) {
        this.minNumberOfRepayments = minNumberOfRepayments;
    }

    public int getMaxNumberOfRepayments() {
        return maxNumberOfRepayments;
    }

    public void setMaxNumberOfRepayments(int maxNumberOfRepayments) {
        this.maxNumberOfRepayments = maxNumberOfRepayments;
    }

    public int getRepaymentEvery() {
        return repaymentEvery;
    }

    public void setRepaymentEvery(int repaymentEvery) {
        this.repaymentEvery = repaymentEvery;
    }

    public RepaymentFrequencyTypeBean getRepaymentFrequencyType() {
        return repaymentFrequencyType;
    }

    public void setRepaymentFrequencyType(RepaymentFrequencyTypeBean repaymentFrequencyType) {
        this.repaymentFrequencyType = repaymentFrequencyType;
    }

    public double getInterestRatePerPeriod() {
        return interestRatePerPeriod;
    }

    public void setInterestRatePerPeriod(double interestRatePerPeriod) {
        this.interestRatePerPeriod = interestRatePerPeriod;
    }

    public double getMinInterestRatePerPeriod() {
        return minInterestRatePerPeriod;
    }

    public void setMinInterestRatePerPeriod(double minInterestRatePerPeriod) {
        this.minInterestRatePerPeriod = minInterestRatePerPeriod;
    }

    public double getMaxInterestRatePerPeriod() {
        return maxInterestRatePerPeriod;
    }

    public void setMaxInterestRatePerPeriod(double maxInterestRatePerPeriod) {
        this.maxInterestRatePerPeriod = maxInterestRatePerPeriod;
    }

    public InterestRateFrequencyTypeBean getInterestRateFrequencyType() {
        return interestRateFrequencyType;
    }

    public void setInterestRateFrequencyType(InterestRateFrequencyTypeBean interestRateFrequencyType) {
        this.interestRateFrequencyType = interestRateFrequencyType;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public void setAnnualInterestRate(double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    public boolean isIsLinkedToFloatingInterestRates() {
        return isLinkedToFloatingInterestRates;
    }

    public void setIsLinkedToFloatingInterestRates(boolean isLinkedToFloatingInterestRates) {
        this.isLinkedToFloatingInterestRates = isLinkedToFloatingInterestRates;
    }

    public boolean isIsFloatingInterestRateCalculationAllowed() {
        return isFloatingInterestRateCalculationAllowed;
    }

    public void setIsFloatingInterestRateCalculationAllowed(boolean isFloatingInterestRateCalculationAllowed) {
        this.isFloatingInterestRateCalculationAllowed = isFloatingInterestRateCalculationAllowed;
    }

    public boolean isAllowVariableInstallments() {
        return allowVariableInstallments;
    }

    public void setAllowVariableInstallments(boolean allowVariableInstallments) {
        this.allowVariableInstallments = allowVariableInstallments;
    }

    public int getMinimumGap() {
        return minimumGap;
    }

    public void setMinimumGap(int minimumGap) {
        this.minimumGap = minimumGap;
    }

    public int getMaximumGap() {
        return maximumGap;
    }

    public void setMaximumGap(int maximumGap) {
        this.maximumGap = maximumGap;
    }

    public AmortizationTypeBean getAmortizationType() {
        return amortizationType;
    }

    public void setAmortizationType(AmortizationTypeBean amortizationType) {
        this.amortizationType = amortizationType;
    }

    public InterestTypeBean getInterestType() {
        return interestType;
    }

    public void setInterestType(InterestTypeBean interestType) {
        this.interestType = interestType;
    }

    public InterestCalculationPeriodTypeBean getInterestCalculationPeriodType() {
        return interestCalculationPeriodType;
    }

    public void setInterestCalculationPeriodType(InterestCalculationPeriodTypeBean interestCalculationPeriodType) {
        this.interestCalculationPeriodType = interestCalculationPeriodType;
    }

    public boolean isAllowPartialPeriodInterestCalcualtion() {
        return allowPartialPeriodInterestCalcualtion;
    }

    public void setAllowPartialPeriodInterestCalcualtion(boolean allowPartialPeriodInterestCalcualtion) {
        this.allowPartialPeriodInterestCalcualtion = allowPartialPeriodInterestCalcualtion;
    }

    public int getInArrearsTolerance() {
        return inArrearsTolerance;
    }

    public void setInArrearsTolerance(int inArrearsTolerance) {
        this.inArrearsTolerance = inArrearsTolerance;
    }

    public int getTransactionProcessingStrategyId() {
        return transactionProcessingStrategyId;
    }

    public void setTransactionProcessingStrategyId(int transactionProcessingStrategyId) {
        this.transactionProcessingStrategyId = transactionProcessingStrategyId;
    }

    public String getTransactionProcessingStrategyName() {
        return transactionProcessingStrategyName;
    }

    public void setTransactionProcessingStrategyName(String transactionProcessingStrategyName) {
        this.transactionProcessingStrategyName = transactionProcessingStrategyName;
    }

    public int getOverdueDaysForNPA() {
        return overdueDaysForNPA;
    }

    public void setOverdueDaysForNPA(int overdueDaysForNPA) {
        this.overdueDaysForNPA = overdueDaysForNPA;
    }

    public DaysInMonthTypeBean getDaysInMonthType() {
        return daysInMonthType;
    }

    public void setDaysInMonthType(DaysInMonthTypeBean daysInMonthType) {
        this.daysInMonthType = daysInMonthType;
    }

    public DaysInYearTypeBean getDaysInYearType() {
        return daysInYearType;
    }

    public void setDaysInYearType(DaysInYearTypeBean daysInYearType) {
        this.daysInYearType = daysInYearType;
    }

    public boolean isIsInterestRecalculationEnabled() {
        return isInterestRecalculationEnabled;
    }

    public void setIsInterestRecalculationEnabled(boolean isInterestRecalculationEnabled) {
        this.isInterestRecalculationEnabled = isInterestRecalculationEnabled;
    }

    public int getMinimumDaysBetweenDisbursalAndFirstRepayment() {
        return minimumDaysBetweenDisbursalAndFirstRepayment;
    }

    public void setMinimumDaysBetweenDisbursalAndFirstRepayment(int minimumDaysBetweenDisbursalAndFirstRepayment) {
        this.minimumDaysBetweenDisbursalAndFirstRepayment = minimumDaysBetweenDisbursalAndFirstRepayment;
    }

    public boolean isCanDefineInstallmentAmount() {
        return canDefineInstallmentAmount;
    }

    public void setCanDefineInstallmentAmount(boolean canDefineInstallmentAmount) {
        this.canDefineInstallmentAmount = canDefineInstallmentAmount;
    }

    public int getInstallmentAmountInMultiplesOf() {
        return installmentAmountInMultiplesOf;
    }

    public void setInstallmentAmountInMultiplesOf(int installmentAmountInMultiplesOf) {
        this.installmentAmountInMultiplesOf = installmentAmountInMultiplesOf;
    }

    public boolean isReverseOverdueDaysNPAInterest() {
        return reverseOverdueDaysNPAInterest;
    }

    public void setReverseOverdueDaysNPAInterest(boolean reverseOverdueDaysNPAInterest) {
        this.reverseOverdueDaysNPAInterest = reverseOverdueDaysNPAInterest;
    }

    public boolean isCanAutoAllocateOverpayments() {
        return canAutoAllocateOverpayments;
    }

    public void setCanAutoAllocateOverpayments(boolean canAutoAllocateOverpayments) {
        this.canAutoAllocateOverpayments = canAutoAllocateOverpayments;
    }

    public boolean isInDuplum() {
        return inDuplum;
    }

    public void setInDuplum(boolean inDuplum) {
        this.inDuplum = inDuplum;
    }

    public boolean isAutoDisburse() {
        return autoDisburse;
    }

    public void setAutoDisburse(boolean autoDisburse) {
        this.autoDisburse = autoDisburse;
    }

    public boolean isRequiresMandatorySavings() {
        return requiresMandatorySavings;
    }

    public void setRequiresMandatorySavings(boolean requiresMandatorySavings) {
        this.requiresMandatorySavings = requiresMandatorySavings;
    }

    public boolean isRequiresLinkedSavingsAccount() {
        return requiresLinkedSavingsAccount;
    }

    public void setRequiresLinkedSavingsAccount(boolean requiresLinkedSavingsAccount) {
        this.requiresLinkedSavingsAccount = requiresLinkedSavingsAccount;
    }

    public String getCheckNumber() {
        return checkNumber;
    }

    public void setCheckNumber(String checkNumber) {
        this.checkNumber = checkNumber;
    }

    public String getReceiptNumber() {
        return receiptNumber;
    }

    public void setReceiptNumber(String receiptNumber) {
        this.receiptNumber = receiptNumber;
    }

    public AccountingRuleBean getAccountingRule() {
        return accountingRule;
    }

    public void setAccountingRule(AccountingRuleBean accountingRule) {
        this.accountingRule = accountingRule;
    }

    public boolean isCanUseForTopup() {
        return canUseForTopup;
    }

    public void setCanUseForTopup(boolean canUseForTopup) {
        this.canUseForTopup = canUseForTopup;
    }

    public AccountingMappingsBean getAccountingMappings() {
        return accountingMappings;
    }

    public void setAccountingMappings(AccountingMappingsBean accountingMappings) {
        this.accountingMappings = accountingMappings;
    }

    public boolean isMultiDisburseLoan() {
        return multiDisburseLoan;
    }

    public void setMultiDisburseLoan(boolean multiDisburseLoan) {
        this.multiDisburseLoan = multiDisburseLoan;
    }

    public int getMaxTrancheCount() {
        return maxTrancheCount;
    }

    public void setMaxTrancheCount(int maxTrancheCount) {
        this.maxTrancheCount = maxTrancheCount;
    }

    public double getPrincipalThresholdForLastInstallment() {
        return principalThresholdForLastInstallment;
    }

    public void setPrincipalThresholdForLastInstallment(double principalThresholdForLastInstallment) {
        this.principalThresholdForLastInstallment = principalThresholdForLastInstallment;
    }

    public boolean isHoldGuaranteeFunds() {
        return holdGuaranteeFunds;
    }

    public void setHoldGuaranteeFunds(boolean holdGuaranteeFunds) {
        this.holdGuaranteeFunds = holdGuaranteeFunds;
    }

    public boolean isAccountMovesOutOfNPAOnlyOnArrearsCompletion() {
        return accountMovesOutOfNPAOnlyOnArrearsCompletion;
    }

    public void setAccountMovesOutOfNPAOnlyOnArrearsCompletion(boolean accountMovesOutOfNPAOnlyOnArrearsCompletion) {
        this.accountMovesOutOfNPAOnlyOnArrearsCompletion = accountMovesOutOfNPAOnlyOnArrearsCompletion;
    }

    public AllowAttributeOverridesBean getAllowAttributeOverrides() {
        return allowAttributeOverrides;
    }

    public void setAllowAttributeOverrides(AllowAttributeOverridesBean allowAttributeOverrides) {
        this.allowAttributeOverrides = allowAttributeOverrides;
    }

    public boolean isSyncExpectedWithDisbursementDate() {
        return syncExpectedWithDisbursementDate;
    }

    public void setSyncExpectedWithDisbursementDate(boolean syncExpectedWithDisbursementDate) {
        this.syncExpectedWithDisbursementDate = syncExpectedWithDisbursementDate;
    }

    public int getRepayPrincipalEvery() {
        return repayPrincipalEvery;
    }

    public void setRepayPrincipalEvery(int repayPrincipalEvery) {
        this.repayPrincipalEvery = repayPrincipalEvery;
    }

    public int getRepayInterestEvery() {
        return repayInterestEvery;
    }

    public void setRepayInterestEvery(int repayInterestEvery) {
        this.repayInterestEvery = repayInterestEvery;
    }

    public boolean isUseRecurrencePattern() {
        return useRecurrencePattern;
    }

    public void setUseRecurrencePattern(boolean useRecurrencePattern) {
        this.useRecurrencePattern = useRecurrencePattern;
    }

    public boolean isRecalculateInterestOnArrears() {
        return recalculateInterestOnArrears;
    }

    public void setRecalculateInterestOnArrears(boolean recalculateInterestOnArrears) {
        this.recalculateInterestOnArrears = recalculateInterestOnArrears;
    }

    public StateBean getState() {
        return state;
    }

    public void setState(StateBean state) {
        this.state = state;
    }

    public List<ChargesBean> getCharges() {
        return charges;
    }

    public void setCharges(List<ChargesBean> charges) {
        this.charges = charges;
    }

    public List<?> getPrincipalVariationsForBorrowerCycle() {
        return principalVariationsForBorrowerCycle;
    }

    public void setPrincipalVariationsForBorrowerCycle(List<?> principalVariationsForBorrowerCycle) {
        this.principalVariationsForBorrowerCycle = principalVariationsForBorrowerCycle;
    }

    public List<?> getInterestRateVariationsForBorrowerCycle() {
        return interestRateVariationsForBorrowerCycle;
    }

    public void setInterestRateVariationsForBorrowerCycle(List<?> interestRateVariationsForBorrowerCycle) {
        this.interestRateVariationsForBorrowerCycle = interestRateVariationsForBorrowerCycle;
    }

    public List<?> getNumberOfRepaymentVariationsForBorrowerCycle() {
        return numberOfRepaymentVariationsForBorrowerCycle;
    }

    public void setNumberOfRepaymentVariationsForBorrowerCycle(List<?> numberOfRepaymentVariationsForBorrowerCycle) {
        this.numberOfRepaymentVariationsForBorrowerCycle = numberOfRepaymentVariationsForBorrowerCycle;
    }

    public List<PaymentChannelToFundSourceMappingsBean> getPaymentChannelToFundSourceMappings() {
        return paymentChannelToFundSourceMappings;
    }

    public void setPaymentChannelToFundSourceMappings(List<PaymentChannelToFundSourceMappingsBean> paymentChannelToFundSourceMappings) {
        this.paymentChannelToFundSourceMappings = paymentChannelToFundSourceMappings;
    }

    public List<FeeToIncomeAccountMappingsBean> getFeeToIncomeAccountMappings() {
        return feeToIncomeAccountMappings;
    }

    public void setFeeToIncomeAccountMappings(List<FeeToIncomeAccountMappingsBean> feeToIncomeAccountMappings) {
        this.feeToIncomeAccountMappings = feeToIncomeAccountMappings;
    }

    public List<PenaltyToIncomeAccountMappingsBean> getPenaltyToIncomeAccountMappings() {
        return penaltyToIncomeAccountMappings;
    }

    public void setPenaltyToIncomeAccountMappings(List<PenaltyToIncomeAccountMappingsBean> penaltyToIncomeAccountMappings) {
        this.penaltyToIncomeAccountMappings = penaltyToIncomeAccountMappings;
    }

    public List<?> getCreditChecks() {
        return creditChecks;
    }

    public void setCreditChecks(List<?> creditChecks) {
        this.creditChecks = creditChecks;
    }

    public List<FeeReceivableToIncomeAccountMappingsBean> getFeeReceivableToIncomeAccountMappings() {
        return feeReceivableToIncomeAccountMappings;
    }

    public void setFeeReceivableToIncomeAccountMappings(List<FeeReceivableToIncomeAccountMappingsBean> feeReceivableToIncomeAccountMappings) {
        this.feeReceivableToIncomeAccountMappings = feeReceivableToIncomeAccountMappings;
    }

    public List<PenaltyReceivableToIncomeAccountMappingsBean> getPenaltyReceivableToIncomeAccountMappings() {
        return penaltyReceivableToIncomeAccountMappings;
    }

    public void setPenaltyReceivableToIncomeAccountMappings(List<PenaltyReceivableToIncomeAccountMappingsBean> penaltyReceivableToIncomeAccountMappings) {
        this.penaltyReceivableToIncomeAccountMappings = penaltyReceivableToIncomeAccountMappings;
    }

    public List<?> getRecurrencePatterns() {
        return recurrencePatterns;
    }

    public void setRecurrencePatterns(List<?> recurrencePatterns) {
        this.recurrencePatterns = recurrencePatterns;
    }

    public static class ProductGroupBean {
        /**
         * id : 359
         * name : Individual Loan
         * hierarchy : .359.
         * type : LOAN
         */

        private int id;
        private String name;
        private String hierarchy;
        private String type;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getHierarchy() {
            return hierarchy;
        }

        public void setHierarchy(String hierarchy) {
            this.hierarchy = hierarchy;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }
    }

    public static class CurrencyBean {
        /**
         * code : KES
         * name : Kenyan Shilling
         * decimalPlaces : 2
         * inMultiplesOf : 1
         * displaySymbol : KSh
         * nameCode : currency.KES
         * displayLabel : Kenyan Shilling (KSh)
         */

        private String code;
        private String name;
        private int decimalPlaces;
        private int inMultiplesOf;
        private String displaySymbol;
        private String nameCode;
        private String displayLabel;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getDecimalPlaces() {
            return decimalPlaces;
        }

        public void setDecimalPlaces(int decimalPlaces) {
            this.decimalPlaces = decimalPlaces;
        }

        public int getInMultiplesOf() {
            return inMultiplesOf;
        }

        public void setInMultiplesOf(int inMultiplesOf) {
            this.inMultiplesOf = inMultiplesOf;
        }

        public String getDisplaySymbol() {
            return displaySymbol;
        }

        public void setDisplaySymbol(String displaySymbol) {
            this.displaySymbol = displaySymbol;
        }

        public String getNameCode() {
            return nameCode;
        }

        public void setNameCode(String nameCode) {
            this.nameCode = nameCode;
        }

        public String getDisplayLabel() {
            return displayLabel;
        }

        public void setDisplayLabel(String displayLabel) {
            this.displayLabel = displayLabel;
        }
    }

    public static class RepaymentFrequencyTypeBean {
        /**
         * id : 2
         * code : repaymentFrequency.periodFrequencyType.months
         * value : Months
         */

        private int id;
        private String code;
        private String value;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    public static class InterestRateFrequencyTypeBean {
        /**
         * id : 2
         * code : interestRateFrequency.periodFrequencyType.months
         * value : Per month
         */

        private int id;
        private String code;
        private String value;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    public static class AmortizationTypeBean {
        /**
         * id : 1
         * code : amortizationType.equal.installments
         * value : Equal installments
         */

        private int id;
        private String code;
        private String value;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    public static class InterestTypeBean {
        /**
         * id : 1
         * code : interestType.flat
         * value : Flat
         */

        private int id;
        private String code;
        private String value;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    public static class InterestCalculationPeriodTypeBean {
        /**
         * id : 0
         * code : interestCalculationPeriodType.daily
         * value : Daily
         */

        private int id;
        private String code;
        private String value;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    public static class DaysInMonthTypeBean {
        /**
         * id : 1
         * code : DaysInMonthType.actual
         * value : Actual
         */

        private int id;
        private String code;
        private String value;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    public static class DaysInYearTypeBean {
        /**
         * id : 1
         * code : DaysInYearType.actual
         * value : Actual
         */

        private int id;
        private String code;
        private String value;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    public static class AccountingRuleBean {
        /**
         * id : 3
         * code : accountingRuleType.accrual.periodic
         * value : ACCRUAL PERIODIC
         */

        private int id;
        private String code;
        private String value;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    public static class AccountingMappingsBean {
        /**
         * fundSourceAccount : {"id":50,"name":"CBA KES 7743830059","glCode":"303212"}
         * loanPortfolioAccount : {"id":76,"name":"Lipa Later Loans","glCode":"302240"}
         * transfersInSuspenseAccount : {"id":4,"name":"Asset Transfer Control","glCode":"10003"}
         * receivableInterestAccount : {"id":81,"name":"Interest Receivable - Lipa Later Loans","glCode":"302513"}
         * receivableFeeAccount : {"id":87,"name":"Fees Receivable  - Lipa Later Loans","glCode":"302533"}
         * receivablePenaltyAccount : {"id":92,"name":"Penalties & charges Receivable  - Lipa Later Loans","glCode":"302524"}
         * interestOnLoanAccount : {"id":215,"name":"Interest on Lipa Later Loans","glCode":"102130"}
         * incomeFromFeeAccount : {"id":219,"name":"Application Fees - Business","glCode":"104110"}
         * incomeFromPenaltyAccount : {"id":228,"name":"Penalties & charges","glCode":"104180"}
         * incomeFromRecoveryAccount : {"id":30,"name":"Bad Debt Recovered","glCode":"104201"}
         * writeOffAccount : {"id":97,"name":"Bad Debts ","glCode":"204201"}
         * interestWriteOffAccount : {"id":97,"name":"Bad Debts ","glCode":"204201"}
         * overpaymentLiabilityAccount : {"id":207,"name":"Client Overpayment","glCode":"401212"}
         * suspendedInterestIncomeAccountId : {"id":1,"name":"Suspended Interest Income","glCode":"20002"}
         * suspendedFeeIncomeAccountId : {"id":1,"name":"Suspended Interest Income","glCode":"20002"}
         * suspendedPenaltyIncomeAccountId : {"id":1,"name":"Suspended Interest Income","glCode":"20002"}
         * feeWriteOffAccount : {"id":97,"name":"Bad Debts ","glCode":"204201"}
         * penaltyWriteOffAccount : {"id":97,"name":"Bad Debts ","glCode":"204201"}
         */

        private FundSourceAccountBean fundSourceAccount;
        private LoanPortfolioAccountBean loanPortfolioAccount;
        private TransfersInSuspenseAccountBean transfersInSuspenseAccount;
        private ReceivableInterestAccountBean receivableInterestAccount;
        private ReceivableFeeAccountBean receivableFeeAccount;
        private ReceivablePenaltyAccountBean receivablePenaltyAccount;
        private InterestOnLoanAccountBean interestOnLoanAccount;
        private IncomeFromFeeAccountBean incomeFromFeeAccount;
        private IncomeFromPenaltyAccountBean incomeFromPenaltyAccount;
        private IncomeFromRecoveryAccountBean incomeFromRecoveryAccount;
        private WriteOffAccountBean writeOffAccount;
        private InterestWriteOffAccountBean interestWriteOffAccount;
        private OverpaymentLiabilityAccountBean overpaymentLiabilityAccount;
        private SuspendedInterestIncomeAccountIdBean suspendedInterestIncomeAccountId;
        private SuspendedFeeIncomeAccountIdBean suspendedFeeIncomeAccountId;
        private SuspendedPenaltyIncomeAccountIdBean suspendedPenaltyIncomeAccountId;
        private FeeWriteOffAccountBean feeWriteOffAccount;
        private PenaltyWriteOffAccountBean penaltyWriteOffAccount;

        public FundSourceAccountBean getFundSourceAccount() {
            return fundSourceAccount;
        }

        public void setFundSourceAccount(FundSourceAccountBean fundSourceAccount) {
            this.fundSourceAccount = fundSourceAccount;
        }

        public LoanPortfolioAccountBean getLoanPortfolioAccount() {
            return loanPortfolioAccount;
        }

        public void setLoanPortfolioAccount(LoanPortfolioAccountBean loanPortfolioAccount) {
            this.loanPortfolioAccount = loanPortfolioAccount;
        }

        public TransfersInSuspenseAccountBean getTransfersInSuspenseAccount() {
            return transfersInSuspenseAccount;
        }

        public void setTransfersInSuspenseAccount(TransfersInSuspenseAccountBean transfersInSuspenseAccount) {
            this.transfersInSuspenseAccount = transfersInSuspenseAccount;
        }

        public ReceivableInterestAccountBean getReceivableInterestAccount() {
            return receivableInterestAccount;
        }

        public void setReceivableInterestAccount(ReceivableInterestAccountBean receivableInterestAccount) {
            this.receivableInterestAccount = receivableInterestAccount;
        }

        public ReceivableFeeAccountBean getReceivableFeeAccount() {
            return receivableFeeAccount;
        }

        public void setReceivableFeeAccount(ReceivableFeeAccountBean receivableFeeAccount) {
            this.receivableFeeAccount = receivableFeeAccount;
        }

        public ReceivablePenaltyAccountBean getReceivablePenaltyAccount() {
            return receivablePenaltyAccount;
        }

        public void setReceivablePenaltyAccount(ReceivablePenaltyAccountBean receivablePenaltyAccount) {
            this.receivablePenaltyAccount = receivablePenaltyAccount;
        }

        public InterestOnLoanAccountBean getInterestOnLoanAccount() {
            return interestOnLoanAccount;
        }

        public void setInterestOnLoanAccount(InterestOnLoanAccountBean interestOnLoanAccount) {
            this.interestOnLoanAccount = interestOnLoanAccount;
        }

        public IncomeFromFeeAccountBean getIncomeFromFeeAccount() {
            return incomeFromFeeAccount;
        }

        public void setIncomeFromFeeAccount(IncomeFromFeeAccountBean incomeFromFeeAccount) {
            this.incomeFromFeeAccount = incomeFromFeeAccount;
        }

        public IncomeFromPenaltyAccountBean getIncomeFromPenaltyAccount() {
            return incomeFromPenaltyAccount;
        }

        public void setIncomeFromPenaltyAccount(IncomeFromPenaltyAccountBean incomeFromPenaltyAccount) {
            this.incomeFromPenaltyAccount = incomeFromPenaltyAccount;
        }

        public IncomeFromRecoveryAccountBean getIncomeFromRecoveryAccount() {
            return incomeFromRecoveryAccount;
        }

        public void setIncomeFromRecoveryAccount(IncomeFromRecoveryAccountBean incomeFromRecoveryAccount) {
            this.incomeFromRecoveryAccount = incomeFromRecoveryAccount;
        }

        public WriteOffAccountBean getWriteOffAccount() {
            return writeOffAccount;
        }

        public void setWriteOffAccount(WriteOffAccountBean writeOffAccount) {
            this.writeOffAccount = writeOffAccount;
        }

        public InterestWriteOffAccountBean getInterestWriteOffAccount() {
            return interestWriteOffAccount;
        }

        public void setInterestWriteOffAccount(InterestWriteOffAccountBean interestWriteOffAccount) {
            this.interestWriteOffAccount = interestWriteOffAccount;
        }

        public OverpaymentLiabilityAccountBean getOverpaymentLiabilityAccount() {
            return overpaymentLiabilityAccount;
        }

        public void setOverpaymentLiabilityAccount(OverpaymentLiabilityAccountBean overpaymentLiabilityAccount) {
            this.overpaymentLiabilityAccount = overpaymentLiabilityAccount;
        }

        public SuspendedInterestIncomeAccountIdBean getSuspendedInterestIncomeAccountId() {
            return suspendedInterestIncomeAccountId;
        }

        public void setSuspendedInterestIncomeAccountId(SuspendedInterestIncomeAccountIdBean suspendedInterestIncomeAccountId) {
            this.suspendedInterestIncomeAccountId = suspendedInterestIncomeAccountId;
        }

        public SuspendedFeeIncomeAccountIdBean getSuspendedFeeIncomeAccountId() {
            return suspendedFeeIncomeAccountId;
        }

        public void setSuspendedFeeIncomeAccountId(SuspendedFeeIncomeAccountIdBean suspendedFeeIncomeAccountId) {
            this.suspendedFeeIncomeAccountId = suspendedFeeIncomeAccountId;
        }

        public SuspendedPenaltyIncomeAccountIdBean getSuspendedPenaltyIncomeAccountId() {
            return suspendedPenaltyIncomeAccountId;
        }

        public void setSuspendedPenaltyIncomeAccountId(SuspendedPenaltyIncomeAccountIdBean suspendedPenaltyIncomeAccountId) {
            this.suspendedPenaltyIncomeAccountId = suspendedPenaltyIncomeAccountId;
        }

        public FeeWriteOffAccountBean getFeeWriteOffAccount() {
            return feeWriteOffAccount;
        }

        public void setFeeWriteOffAccount(FeeWriteOffAccountBean feeWriteOffAccount) {
            this.feeWriteOffAccount = feeWriteOffAccount;
        }

        public PenaltyWriteOffAccountBean getPenaltyWriteOffAccount() {
            return penaltyWriteOffAccount;
        }

        public void setPenaltyWriteOffAccount(PenaltyWriteOffAccountBean penaltyWriteOffAccount) {
            this.penaltyWriteOffAccount = penaltyWriteOffAccount;
        }

        public static class FundSourceAccountBean {
            /**
             * id : 50
             * name : CBA KES 7743830059
             * glCode : 303212
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class LoanPortfolioAccountBean {
            /**
             * id : 76
             * name : Lipa Later Loans
             * glCode : 302240
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class TransfersInSuspenseAccountBean {
            /**
             * id : 4
             * name : Asset Transfer Control
             * glCode : 10003
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class ReceivableInterestAccountBean {
            /**
             * id : 81
             * name : Interest Receivable - Lipa Later Loans
             * glCode : 302513
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class ReceivableFeeAccountBean {
            /**
             * id : 87
             * name : Fees Receivable  - Lipa Later Loans
             * glCode : 302533
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class ReceivablePenaltyAccountBean {
            /**
             * id : 92
             * name : Penalties & charges Receivable  - Lipa Later Loans
             * glCode : 302524
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class InterestOnLoanAccountBean {
            /**
             * id : 215
             * name : Interest on Lipa Later Loans
             * glCode : 102130
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class IncomeFromFeeAccountBean {
            /**
             * id : 219
             * name : Application Fees - Business
             * glCode : 104110
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class IncomeFromPenaltyAccountBean {
            /**
             * id : 228
             * name : Penalties & charges
             * glCode : 104180
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class IncomeFromRecoveryAccountBean {
            /**
             * id : 30
             * name : Bad Debt Recovered
             * glCode : 104201
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class WriteOffAccountBean {
            /**
             * id : 97
             * name : Bad Debts
             * glCode : 204201
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class InterestWriteOffAccountBean {
            /**
             * id : 97
             * name : Bad Debts
             * glCode : 204201
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class OverpaymentLiabilityAccountBean {
            /**
             * id : 207
             * name : Client Overpayment
             * glCode : 401212
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class SuspendedInterestIncomeAccountIdBean {
            /**
             * id : 1
             * name : Suspended Interest Income
             * glCode : 20002
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class SuspendedFeeIncomeAccountIdBean {
            /**
             * id : 1
             * name : Suspended Interest Income
             * glCode : 20002
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class SuspendedPenaltyIncomeAccountIdBean {
            /**
             * id : 1
             * name : Suspended Interest Income
             * glCode : 20002
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class FeeWriteOffAccountBean {
            /**
             * id : 97
             * name : Bad Debts
             * glCode : 204201
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }

        public static class PenaltyWriteOffAccountBean {
            /**
             * id : 97
             * name : Bad Debts
             * glCode : 204201
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }
    }

    public static class AllowAttributeOverridesBean {
        /**
         * amortizationType : false
         * interestType : false
         * transactionProcessingStrategyId : false
         * interestCalculationPeriodType : false
         * repaymentEvery : true
         * graceOnPrincipalAndInterestPayment : true
         * graceOnArrearsAgeing : false
         * standingInstruction : false
         * allowAdditionalCharges : true
         * multipleBalloonRepayments : false
         */

        private boolean amortizationType;
        private boolean interestType;
        private boolean transactionProcessingStrategyId;
        private boolean interestCalculationPeriodType;
        private boolean repaymentEvery;
        private boolean graceOnPrincipalAndInterestPayment;
        private boolean graceOnArrearsAgeing;
        private boolean standingInstruction;
        private boolean allowAdditionalCharges;
        private boolean multipleBalloonRepayments;

        public boolean isAmortizationType() {
            return amortizationType;
        }

        public void setAmortizationType(boolean amortizationType) {
            this.amortizationType = amortizationType;
        }

        public boolean isInterestType() {
            return interestType;
        }

        public void setInterestType(boolean interestType) {
            this.interestType = interestType;
        }

        public boolean isTransactionProcessingStrategyId() {
            return transactionProcessingStrategyId;
        }

        public void setTransactionProcessingStrategyId(boolean transactionProcessingStrategyId) {
            this.transactionProcessingStrategyId = transactionProcessingStrategyId;
        }

        public boolean isInterestCalculationPeriodType() {
            return interestCalculationPeriodType;
        }

        public void setInterestCalculationPeriodType(boolean interestCalculationPeriodType) {
            this.interestCalculationPeriodType = interestCalculationPeriodType;
        }

        public boolean isRepaymentEvery() {
            return repaymentEvery;
        }

        public void setRepaymentEvery(boolean repaymentEvery) {
            this.repaymentEvery = repaymentEvery;
        }

        public boolean isGraceOnPrincipalAndInterestPayment() {
            return graceOnPrincipalAndInterestPayment;
        }

        public void setGraceOnPrincipalAndInterestPayment(boolean graceOnPrincipalAndInterestPayment) {
            this.graceOnPrincipalAndInterestPayment = graceOnPrincipalAndInterestPayment;
        }

        public boolean isGraceOnArrearsAgeing() {
            return graceOnArrearsAgeing;
        }

        public void setGraceOnArrearsAgeing(boolean graceOnArrearsAgeing) {
            this.graceOnArrearsAgeing = graceOnArrearsAgeing;
        }

        public boolean isStandingInstruction() {
            return standingInstruction;
        }

        public void setStandingInstruction(boolean standingInstruction) {
            this.standingInstruction = standingInstruction;
        }

        public boolean isAllowAdditionalCharges() {
            return allowAdditionalCharges;
        }

        public void setAllowAdditionalCharges(boolean allowAdditionalCharges) {
            this.allowAdditionalCharges = allowAdditionalCharges;
        }

        public boolean isMultipleBalloonRepayments() {
            return multipleBalloonRepayments;
        }

        public void setMultipleBalloonRepayments(boolean multipleBalloonRepayments) {
            this.multipleBalloonRepayments = multipleBalloonRepayments;
        }
    }

    public static class StateBean {
        /**
         * id : 300
         * code : loanProductStatus.active
         * value : Active
         * closed : false
         * active : true
         */

        private int id;
        private String code;
        private String value;
        private boolean closed;
        private boolean active;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public boolean isClosed() {
            return closed;
        }

        public void setClosed(boolean closed) {
            this.closed = closed;
        }

        public boolean isActive() {
            return active;
        }

        public void setActive(boolean active) {
            this.active = active;
        }
    }

    public static class ChargesBean {
        /**
         * id : 24
         * name : Late Payment Penalty - Overdue Installment Fee
         * active : true
         * penalty : true
         * allowOverride : true
         * currency : {"code":"KES","name":"Kenyan Shilling","decimalPlaces":0,"displaySymbol":"KSh","nameCode":"currency.KES","displayLabel":"Kenyan Shilling (KSh)"}
         * amount : 1500.0
         * chargeTimeType : {"id":9,"code":"chargeTimeType.overdueInstallment","value":"Overdue Fees"}
         * chargeAppliesTo : {"id":1,"code":"chargeAppliesTo.loan","value":"Loan"}
         * chargeCalculationType : {"id":1,"code":"chargeCalculationType.flat","value":"Flat"}
         * chargePaymentMode : {"id":0,"code":"chargepaymentmode.regular","value":"Regular"}
         */

        private int id;
        private String name;
        private boolean active;
        private boolean penalty;
        private boolean allowOverride;
        private CurrencyBeanX currency;
        private double amount;
        private ChargeTimeTypeBean chargeTimeType;
        private ChargeAppliesToBean chargeAppliesTo;
        private ChargeCalculationTypeBean chargeCalculationType;
        private ChargePaymentModeBean chargePaymentMode;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public boolean isActive() {
            return active;
        }

        public void setActive(boolean active) {
            this.active = active;
        }

        public boolean isPenalty() {
            return penalty;
        }

        public void setPenalty(boolean penalty) {
            this.penalty = penalty;
        }

        public boolean isAllowOverride() {
            return allowOverride;
        }

        public void setAllowOverride(boolean allowOverride) {
            this.allowOverride = allowOverride;
        }

        public CurrencyBeanX getCurrency() {
            return currency;
        }

        public void setCurrency(CurrencyBeanX currency) {
            this.currency = currency;
        }

        public double getAmount() {
            return amount;
        }

        public void setAmount(double amount) {
            this.amount = amount;
        }

        public ChargeTimeTypeBean getChargeTimeType() {
            return chargeTimeType;
        }

        public void setChargeTimeType(ChargeTimeTypeBean chargeTimeType) {
            this.chargeTimeType = chargeTimeType;
        }

        public ChargeAppliesToBean getChargeAppliesTo() {
            return chargeAppliesTo;
        }

        public void setChargeAppliesTo(ChargeAppliesToBean chargeAppliesTo) {
            this.chargeAppliesTo = chargeAppliesTo;
        }

        public ChargeCalculationTypeBean getChargeCalculationType() {
            return chargeCalculationType;
        }

        public void setChargeCalculationType(ChargeCalculationTypeBean chargeCalculationType) {
            this.chargeCalculationType = chargeCalculationType;
        }

        public ChargePaymentModeBean getChargePaymentMode() {
            return chargePaymentMode;
        }

        public void setChargePaymentMode(ChargePaymentModeBean chargePaymentMode) {
            this.chargePaymentMode = chargePaymentMode;
        }

        public static class CurrencyBeanX {
            /**
             * code : KES
             * name : Kenyan Shilling
             * decimalPlaces : 0
             * displaySymbol : KSh
             * nameCode : currency.KES
             * displayLabel : Kenyan Shilling (KSh)
             */

            private String code;
            private String name;
            private int decimalPlaces;
            private String displaySymbol;
            private String nameCode;
            private String displayLabel;

            public String getCode() {
                return code;
            }

            public void setCode(String code) {
                this.code = code;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public int getDecimalPlaces() {
                return decimalPlaces;
            }

            public void setDecimalPlaces(int decimalPlaces) {
                this.decimalPlaces = decimalPlaces;
            }

            public String getDisplaySymbol() {
                return displaySymbol;
            }

            public void setDisplaySymbol(String displaySymbol) {
                this.displaySymbol = displaySymbol;
            }

            public String getNameCode() {
                return nameCode;
            }

            public void setNameCode(String nameCode) {
                this.nameCode = nameCode;
            }

            public String getDisplayLabel() {
                return displayLabel;
            }

            public void setDisplayLabel(String displayLabel) {
                this.displayLabel = displayLabel;
            }
        }

        public static class ChargeTimeTypeBean {
            /**
             * id : 9
             * code : chargeTimeType.overdueInstallment
             * value : Overdue Fees
             */

            private int id;
            private String code;
            private String value;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getCode() {
                return code;
            }

            public void setCode(String code) {
                this.code = code;
            }

            public String getValue() {
                return value;
            }

            public void setValue(String value) {
                this.value = value;
            }
        }

        public static class ChargeAppliesToBean {
            /**
             * id : 1
             * code : chargeAppliesTo.loan
             * value : Loan
             */

            private int id;
            private String code;
            private String value;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getCode() {
                return code;
            }

            public void setCode(String code) {
                this.code = code;
            }

            public String getValue() {
                return value;
            }

            public void setValue(String value) {
                this.value = value;
            }
        }

        public static class ChargeCalculationTypeBean {
            /**
             * id : 1
             * code : chargeCalculationType.flat
             * value : Flat
             */

            private int id;
            private String code;
            private String value;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getCode() {
                return code;
            }

            public void setCode(String code) {
                this.code = code;
            }

            public String getValue() {
                return value;
            }

            public void setValue(String value) {
                this.value = value;
            }
        }

        public static class ChargePaymentModeBean {
            /**
             * id : 0
             * code : chargepaymentmode.regular
             * value : Regular
             */

            private int id;
            private String code;
            private String value;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getCode() {
                return code;
            }

            public void setCode(String code) {
                this.code = code;
            }

            public String getValue() {
                return value;
            }

            public void setValue(String value) {
                this.value = value;
            }
        }
    }

    public static class PaymentChannelToFundSourceMappingsBean {
        /**
         * paymentType : {"id":218,"name":"Bank Transfer","deleted":false}
         * fundSourceAccount : {"id":50,"name":"CBA KES 7743830059","glCode":"303212"}
         */

        private PaymentTypeBean paymentType;
        private FundSourceAccountBeanX fundSourceAccount;

        public PaymentTypeBean getPaymentType() {
            return paymentType;
        }

        public void setPaymentType(PaymentTypeBean paymentType) {
            this.paymentType = paymentType;
        }

        public FundSourceAccountBeanX getFundSourceAccount() {
            return fundSourceAccount;
        }

        public void setFundSourceAccount(FundSourceAccountBeanX fundSourceAccount) {
            this.fundSourceAccount = fundSourceAccount;
        }

        public static class PaymentTypeBean {
            /**
             * id : 218
             * name : Bank Transfer
             * deleted : false
             */

            private int id;
            private String name;
            private boolean deleted;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public boolean isDeleted() {
                return deleted;
            }

            public void setDeleted(boolean deleted) {
                this.deleted = deleted;
            }
        }

        public static class FundSourceAccountBeanX {
            /**
             * id : 50
             * name : CBA KES 7743830059
             * glCode : 303212
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }
    }

    public static class FeeToIncomeAccountMappingsBean {
        /**
         * charge : {"id":1,"name":"Lipa Later Facilitation Fee","active":false,"penalty":false,"allowOverride":false}
         * incomeAccount : {"id":221,"name":"Facilitation Fees","glCode":"104130"}
         */

        private ChargeBean charge;
        private IncomeAccountBean incomeAccount;

        public ChargeBean getCharge() {
            return charge;
        }

        public void setCharge(ChargeBean charge) {
            this.charge = charge;
        }

        public IncomeAccountBean getIncomeAccount() {
            return incomeAccount;
        }

        public void setIncomeAccount(IncomeAccountBean incomeAccount) {
            this.incomeAccount = incomeAccount;
        }

        public static class ChargeBean {
            /**
             * id : 1
             * name : Lipa Later Facilitation Fee
             * active : false
             * penalty : false
             * allowOverride : false
             */

            private int id;
            private String name;
            private boolean active;
            private boolean penalty;
            private boolean allowOverride;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public boolean isActive() {
                return active;
            }

            public void setActive(boolean active) {
                this.active = active;
            }

            public boolean isPenalty() {
                return penalty;
            }

            public void setPenalty(boolean penalty) {
                this.penalty = penalty;
            }

            public boolean isAllowOverride() {
                return allowOverride;
            }

            public void setAllowOverride(boolean allowOverride) {
                this.allowOverride = allowOverride;
            }
        }

        public static class IncomeAccountBean {
            /**
             * id : 221
             * name : Facilitation Fees
             * glCode : 104130
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }
    }

    public static class PenaltyToIncomeAccountMappingsBean {
        /**
         * charge : {"id":18,"name":"Late Payment Penalty","active":false,"penalty":true,"allowOverride":false}
         * incomeAccount : {"id":228,"name":"Penalties & charges","glCode":"104180"}
         */

        private ChargeBeanX charge;
        private IncomeAccountBeanX incomeAccount;

        public ChargeBeanX getCharge() {
            return charge;
        }

        public void setCharge(ChargeBeanX charge) {
            this.charge = charge;
        }

        public IncomeAccountBeanX getIncomeAccount() {
            return incomeAccount;
        }

        public void setIncomeAccount(IncomeAccountBeanX incomeAccount) {
            this.incomeAccount = incomeAccount;
        }

        public static class ChargeBeanX {
            /**
             * id : 18
             * name : Late Payment Penalty
             * active : false
             * penalty : true
             * allowOverride : false
             */

            private int id;
            private String name;
            private boolean active;
            private boolean penalty;
            private boolean allowOverride;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public boolean isActive() {
                return active;
            }

            public void setActive(boolean active) {
                this.active = active;
            }

            public boolean isPenalty() {
                return penalty;
            }

            public void setPenalty(boolean penalty) {
                this.penalty = penalty;
            }

            public boolean isAllowOverride() {
                return allowOverride;
            }

            public void setAllowOverride(boolean allowOverride) {
                this.allowOverride = allowOverride;
            }
        }

        public static class IncomeAccountBeanX {
            /**
             * id : 228
             * name : Penalties & charges
             * glCode : 104180
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }
    }

    public static class FeeReceivableToIncomeAccountMappingsBean {
        /**
         * charge : {"id":1,"name":"Lipa Later Facilitation Fee","active":false,"penalty":false,"allowOverride":false}
         * incomeAccount : {"id":87,"name":"Fees Receivable  - Lipa Later Loans","glCode":"302533"}
         */

        private ChargeBeanXX charge;
        private IncomeAccountBeanXX incomeAccount;

        public ChargeBeanXX getCharge() {
            return charge;
        }

        public void setCharge(ChargeBeanXX charge) {
            this.charge = charge;
        }

        public IncomeAccountBeanXX getIncomeAccount() {
            return incomeAccount;
        }

        public void setIncomeAccount(IncomeAccountBeanXX incomeAccount) {
            this.incomeAccount = incomeAccount;
        }

        public static class ChargeBeanXX {
            /**
             * id : 1
             * name : Lipa Later Facilitation Fee
             * active : false
             * penalty : false
             * allowOverride : false
             */

            private int id;
            private String name;
            private boolean active;
            private boolean penalty;
            private boolean allowOverride;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public boolean isActive() {
                return active;
            }

            public void setActive(boolean active) {
                this.active = active;
            }

            public boolean isPenalty() {
                return penalty;
            }

            public void setPenalty(boolean penalty) {
                this.penalty = penalty;
            }

            public boolean isAllowOverride() {
                return allowOverride;
            }

            public void setAllowOverride(boolean allowOverride) {
                this.allowOverride = allowOverride;
            }
        }

        public static class IncomeAccountBeanXX {
            /**
             * id : 87
             * name : Fees Receivable  - Lipa Later Loans
             * glCode : 302533
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }
    }

    public static class PenaltyReceivableToIncomeAccountMappingsBean {
        /**
         * charge : {"id":18,"name":"Late Payment Penalty","active":false,"penalty":true,"allowOverride":false}
         * incomeAccount : {"id":92,"name":"Penalties & charges Receivable  - Lipa Later Loans","glCode":"302524"}
         */

        private ChargeBeanXXX charge;
        private IncomeAccountBeanXXX incomeAccount;

        public ChargeBeanXXX getCharge() {
            return charge;
        }

        public void setCharge(ChargeBeanXXX charge) {
            this.charge = charge;
        }

        public IncomeAccountBeanXXX getIncomeAccount() {
            return incomeAccount;
        }

        public void setIncomeAccount(IncomeAccountBeanXXX incomeAccount) {
            this.incomeAccount = incomeAccount;
        }

        public static class ChargeBeanXXX {
            /**
             * id : 18
             * name : Late Payment Penalty
             * active : false
             * penalty : true
             * allowOverride : false
             */

            private int id;
            private String name;
            private boolean active;
            private boolean penalty;
            private boolean allowOverride;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public boolean isActive() {
                return active;
            }

            public void setActive(boolean active) {
                this.active = active;
            }

            public boolean isPenalty() {
                return penalty;
            }

            public void setPenalty(boolean penalty) {
                this.penalty = penalty;
            }

            public boolean isAllowOverride() {
                return allowOverride;
            }

            public void setAllowOverride(boolean allowOverride) {
                this.allowOverride = allowOverride;
            }
        }

        public static class IncomeAccountBeanXXX {
            /**
             * id : 92
             * name : Penalties & charges Receivable  - Lipa Later Loans
             * glCode : 302524
             */

            private int id;
            private String name;
            private String glCode;

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getGlCode() {
                return glCode;
            }

            public void setGlCode(String glCode) {
                this.glCode = glCode;
            }
        }
    }
}
