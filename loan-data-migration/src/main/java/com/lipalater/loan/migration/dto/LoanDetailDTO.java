package com.lipalater.loan.migration.dto;

import java.util.List;

public class LoanDetailDTO {

    /**
     * id : 1
     * accountNo : 000000001
     * status : {"id":600,"code":"loanStatusType.closed.obligations.met","value":"Closed (obligations met)","pendingApproval":false,"waitingForDisbursal":false,"active":false,"restructured":false,"closedObligationsMet":true,"closedWrittenOff":false,"closedRescheduled":false,"closed":true,"overpaid":false}
     * clientId : 1660
     * clientAccountNo : 0001-0003-1660
     * clientName : Loise Wanjiku
     * clientOfficeId : 1
     * loanProductId : 3
     * loanProductName : Salary Loan
     * loanProductDescription : Salaried Employee Loan
     * isLoanProductLinkedToFloatingRate : false
     * fundId : 1
     * fundName : default loanfund
     * loanOfficerId : 3
     * loanOfficerName : Kemboi, Jean
     * loanType : {"id":1,"code":"accountType.individual","value":"Individual"}
     * taxOnIncome : {"id":0}
     * currency : {"code":"KES","name":"Kenyan Shilling","decimalPlaces":2,"inMultiplesOf":1,"displaySymbol":"KSh","nameCode":"currency.KES","displayLabel":"Kenyan Shilling (KSh)"}
     * principal : 15400.0
     * approvedPrincipal : 15400.0
     * proposedPrincipal : 15400.0
     * termFrequency : 3
     * termPeriodFrequencyType : {"id":2,"code":"termFrequency.periodFrequencyType.months","value":"Months"}
     * numberOfRepayments : 3
     * repaymentEvery : 1
     * repaymentFrequencyType : {"id":2,"code":"repaymentFrequency.periodFrequencyType.months","value":"Months"}
     * interestRatePerPeriod : 4.0
     * interestRateFrequencyType : {"id":2,"code":"interestRateFrequency.periodFrequencyType.months","value":"Per month"}
     * annualInterestRate : 48.0
     * isFloatingInterestRate : false
     * amortizationType : {"id":1,"code":"amortizationType.equal.installments","value":"Equal installments"}
     * interestType : {"id":1,"code":"interestType.flat","value":"Flat"}
     * interestCalculationPeriodType : {"id":1,"code":"interestCalculationPeriodType.same.as.repayment.period","value":"Same as repayment period"}
     * allowPartialPeriodInterestCalcualtion : false
     * transactionProcessingStrategyId : 1
     * transactionProcessingStrategyName : Penalties, Fees, Interest, Principal order
     * expectedFirstRepaymentOnDate : [2016,2,6]
     * syncDisbursementWithMeeting : false
     * timeline : {"submittedOnDate":[2016,1,7],"submittedByUsername":"musoni","submittedByFirstname":"App","submittedByLastname":"Administrator","approvedOnDate":[2016,1,7],"approvedByUsername":"musoni","approvedByFirstname":"App","approvedByLastname":"Administrator","expectedDisbursementDate":[2016,1,7],"actualDisbursementDate":[2016,1,7],"disbursedByUsername":"musoni","disbursedByFirstname":"App","disbursedByLastname":"Administrator","closedOnDate":[2016,4,7],"closedByUsername":"DISABLED_4_DELETED_jona","closedByFirstname":"Jonathan","closedByLastname":"Kimanthi","expectedMaturityDate":[2016,4,6]}
     * summary : {"currency":{"code":"KES","name":"Kenyan Shilling","decimalPlaces":2,"inMultiplesOf":1,"displaySymbol":"KSh","nameCode":"currency.KES","displayLabel":"Kenyan Shilling (KSh)"},"principalDisbursed":15400,"principalPaid":15400,"principalWrittenOff":0,"principalOutstanding":0,"principalOverdue":0,"interestCharged":1848,"interestTax":0,"interestChargedTaxInclusive":1848,"interestPaid":1848,"interestWaived":0,"interestWrittenOff":0,"interestOutstanding":0,"interestOverdue":0,"feeChargesCharged":0,"taxOnFeeCharges":0,"feeChargesChargedTaxInclusive":0,"feeChargesDueAtDisbursementCharged":0,"feeChargesPaid":0,"feeChargesWaived":0,"feeChargesWrittenOff":0,"feeChargesOutstanding":0,"feeChargesOverdue":0,"penaltyChargesCharged":0,"taxOnPenaltyCharges":0,"penaltyChargesChargedTaxInclusive":0,"penaltyChargesPaid":0,"penaltyChargesWaived":0,"penaltyChargesWrittenOff":0,"penaltyChargesOutstanding":0,"penaltyChargesOverdue":0,"totalExpectedRepayment":17248,"totalRepayment":17248,"totalExpectedCostOfLoan":1848,"totalCostOfLoan":1848,"totalWaived":0,"totalWrittenOff":0,"totalRecovered":0,"totalOutstanding":0,"totalOverdue":0}
     * feeChargesAtDisbursementCharged : 0.0
     * loanCounter : 2
     * loanProductCounter : 2
     * multiDisburseLoan : false
     * canDefineInstallmentAmount : false
     * canDisburse : false
     * canUseForTopup : false
     * isTopup : false
     * closureLoanId : 0
     * inArrears : false
     * isNPA : false
     * overdueCharges : []
     * daysInMonthType : {"id":1,"code":"DaysInMonthType.actual","value":"Actual"}
     * daysInYearType : {"id":1,"code":"DaysInYearType.actual","value":"Actual"}
     * isInterestRecalculationEnabled : false
     * createStandingInstructionAtDisbursement : false
     * paidInAdvance : {"paidInAdvance":0}
     * isVariableInstallmentsAllowed : false
     * minimumGap : 0
     * maximumGap : 0
     * internalRateOfReturn : 0.0
     * effectiveInterestRate : 0.0
     * repayPrincipalEvery : 1
     * repayInterestEvery : 1
     * isInDuplum : false
     * originChannel : HISTORIC
     * officeId : 1
     * officeName : Nairobi HQ
     * stopApplyingPenalty : false
     * installmentAmountInMultiplesOf : 1
     * recalculateInterestOnArrears : false
     * syncInterestChargedFromDateWithActualDisbursementDate : false
     * spreadGracePeriodInterestOverRemainingPeriods : false
     */

    private int id;
    private String accountNo;
    private StatusBean status;
    private int clientId;
    private String clientAccountNo;
    private String clientName;
    private int clientOfficeId;
    private int loanProductId;
    private String loanProductName;
    private String loanProductDescription;
    private boolean isLoanProductLinkedToFloatingRate;
    private int fundId;
    private String fundName;
    private int loanOfficerId;
    private String loanOfficerName;
    private LoanTypeBean loanType;
    private TaxOnIncomeBean taxOnIncome;
    private CurrencyBean currency;
    private double principal;
    private double approvedPrincipal;
    private double proposedPrincipal;
    private int termFrequency;
    private TermPeriodFrequencyTypeBean termPeriodFrequencyType;
    private int numberOfRepayments;
    private int repaymentEvery;
    private RepaymentFrequencyTypeBean repaymentFrequencyType;
    private double interestRatePerPeriod;
    private InterestRateFrequencyTypeBean interestRateFrequencyType;
    private double annualInterestRate;
    private boolean isFloatingInterestRate;
    private AmortizationTypeBean amortizationType;
    private InterestTypeBean interestType;
    private InterestCalculationPeriodTypeBean interestCalculationPeriodType;
    private boolean allowPartialPeriodInterestCalcualtion;
    private int transactionProcessingStrategyId;
    private String transactionProcessingStrategyName;
    private boolean syncDisbursementWithMeeting;
    private TimelineBean timeline;
    private SummaryBean summary;
    private double feeChargesAtDisbursementCharged;
    private int loanCounter;
    private int loanProductCounter;
    private boolean multiDisburseLoan;
    private boolean canDefineInstallmentAmount;
    private boolean canDisburse;
    private boolean canUseForTopup;
    private boolean isTopup;
    private int closureLoanId;
    private boolean inArrears;
    private boolean isNPA;
    private DaysInMonthTypeBean daysInMonthType;
    private DaysInYearTypeBean daysInYearType;
    private boolean isInterestRecalculationEnabled;
    private boolean createStandingInstructionAtDisbursement;
    private PaidInAdvanceBean paidInAdvance;
    private boolean isVariableInstallmentsAllowed;
    private int minimumGap;
    private int maximumGap;
    private double internalRateOfReturn;
    private double effectiveInterestRate;
    private int repayPrincipalEvery;
    private int repayInterestEvery;
    private boolean isInDuplum;
    private String originChannel;
    private int officeId;
    private String officeName;
    private boolean stopApplyingPenalty;
    private int installmentAmountInMultiplesOf;
    private boolean recalculateInterestOnArrears;
    private boolean syncInterestChargedFromDateWithActualDisbursementDate;
    private boolean spreadGracePeriodInterestOverRemainingPeriods;
    private List<Integer> expectedFirstRepaymentOnDate;
    private List<?> overdueCharges;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public StatusBean getStatus() {
        return status;
    }

    public void setStatus(StatusBean status) {
        this.status = status;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public String getClientAccountNo() {
        return clientAccountNo;
    }

    public void setClientAccountNo(String clientAccountNo) {
        this.clientAccountNo = clientAccountNo;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public int getClientOfficeId() {
        return clientOfficeId;
    }

    public void setClientOfficeId(int clientOfficeId) {
        this.clientOfficeId = clientOfficeId;
    }

    public int getLoanProductId() {
        return loanProductId;
    }

    public void setLoanProductId(int loanProductId) {
        this.loanProductId = loanProductId;
    }

    public String getLoanProductName() {
        return loanProductName;
    }

    public void setLoanProductName(String loanProductName) {
        this.loanProductName = loanProductName;
    }

    public String getLoanProductDescription() {
        return loanProductDescription;
    }

    public void setLoanProductDescription(String loanProductDescription) {
        this.loanProductDescription = loanProductDescription;
    }

    public boolean isIsLoanProductLinkedToFloatingRate() {
        return isLoanProductLinkedToFloatingRate;
    }

    public void setIsLoanProductLinkedToFloatingRate(boolean isLoanProductLinkedToFloatingRate) {
        this.isLoanProductLinkedToFloatingRate = isLoanProductLinkedToFloatingRate;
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

    public int getLoanOfficerId() {
        return loanOfficerId;
    }

    public void setLoanOfficerId(int loanOfficerId) {
        this.loanOfficerId = loanOfficerId;
    }

    public String getLoanOfficerName() {
        return loanOfficerName;
    }

    public void setLoanOfficerName(String loanOfficerName) {
        this.loanOfficerName = loanOfficerName;
    }

    public LoanTypeBean getLoanType() {
        return loanType;
    }

    public void setLoanType(LoanTypeBean loanType) {
        this.loanType = loanType;
    }

    public TaxOnIncomeBean getTaxOnIncome() {
        return taxOnIncome;
    }

    public void setTaxOnIncome(TaxOnIncomeBean taxOnIncome) {
        this.taxOnIncome = taxOnIncome;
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

    public double getApprovedPrincipal() {
        return approvedPrincipal;
    }

    public void setApprovedPrincipal(double approvedPrincipal) {
        this.approvedPrincipal = approvedPrincipal;
    }

    public double getProposedPrincipal() {
        return proposedPrincipal;
    }

    public void setProposedPrincipal(double proposedPrincipal) {
        this.proposedPrincipal = proposedPrincipal;
    }

    public int getTermFrequency() {
        return termFrequency;
    }

    public void setTermFrequency(int termFrequency) {
        this.termFrequency = termFrequency;
    }

    public TermPeriodFrequencyTypeBean getTermPeriodFrequencyType() {
        return termPeriodFrequencyType;
    }

    public void setTermPeriodFrequencyType(TermPeriodFrequencyTypeBean termPeriodFrequencyType) {
        this.termPeriodFrequencyType = termPeriodFrequencyType;
    }

    public int getNumberOfRepayments() {
        return numberOfRepayments;
    }

    public void setNumberOfRepayments(int numberOfRepayments) {
        this.numberOfRepayments = numberOfRepayments;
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

    public boolean isIsFloatingInterestRate() {
        return isFloatingInterestRate;
    }

    public void setIsFloatingInterestRate(boolean isFloatingInterestRate) {
        this.isFloatingInterestRate = isFloatingInterestRate;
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

    public boolean isSyncDisbursementWithMeeting() {
        return syncDisbursementWithMeeting;
    }

    public void setSyncDisbursementWithMeeting(boolean syncDisbursementWithMeeting) {
        this.syncDisbursementWithMeeting = syncDisbursementWithMeeting;
    }

    public TimelineBean getTimeline() {
        return timeline;
    }

    public void setTimeline(TimelineBean timeline) {
        this.timeline = timeline;
    }

    public SummaryBean getSummary() {
        return summary;
    }

    public void setSummary(SummaryBean summary) {
        this.summary = summary;
    }

    public double getFeeChargesAtDisbursementCharged() {
        return feeChargesAtDisbursementCharged;
    }

    public void setFeeChargesAtDisbursementCharged(double feeChargesAtDisbursementCharged) {
        this.feeChargesAtDisbursementCharged = feeChargesAtDisbursementCharged;
    }

    public int getLoanCounter() {
        return loanCounter;
    }

    public void setLoanCounter(int loanCounter) {
        this.loanCounter = loanCounter;
    }

    public int getLoanProductCounter() {
        return loanProductCounter;
    }

    public void setLoanProductCounter(int loanProductCounter) {
        this.loanProductCounter = loanProductCounter;
    }

    public boolean isMultiDisburseLoan() {
        return multiDisburseLoan;
    }

    public void setMultiDisburseLoan(boolean multiDisburseLoan) {
        this.multiDisburseLoan = multiDisburseLoan;
    }

    public boolean isCanDefineInstallmentAmount() {
        return canDefineInstallmentAmount;
    }

    public void setCanDefineInstallmentAmount(boolean canDefineInstallmentAmount) {
        this.canDefineInstallmentAmount = canDefineInstallmentAmount;
    }

    public boolean isCanDisburse() {
        return canDisburse;
    }

    public void setCanDisburse(boolean canDisburse) {
        this.canDisburse = canDisburse;
    }

    public boolean isCanUseForTopup() {
        return canUseForTopup;
    }

    public void setCanUseForTopup(boolean canUseForTopup) {
        this.canUseForTopup = canUseForTopup;
    }

    public boolean isIsTopup() {
        return isTopup;
    }

    public void setIsTopup(boolean isTopup) {
        this.isTopup = isTopup;
    }

    public int getClosureLoanId() {
        return closureLoanId;
    }

    public void setClosureLoanId(int closureLoanId) {
        this.closureLoanId = closureLoanId;
    }

    public boolean isInArrears() {
        return inArrears;
    }

    public void setInArrears(boolean inArrears) {
        this.inArrears = inArrears;
    }

    public boolean isIsNPA() {
        return isNPA;
    }

    public void setIsNPA(boolean isNPA) {
        this.isNPA = isNPA;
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

    public boolean isCreateStandingInstructionAtDisbursement() {
        return createStandingInstructionAtDisbursement;
    }

    public void setCreateStandingInstructionAtDisbursement(boolean createStandingInstructionAtDisbursement) {
        this.createStandingInstructionAtDisbursement = createStandingInstructionAtDisbursement;
    }

    public PaidInAdvanceBean getPaidInAdvance() {
        return paidInAdvance;
    }

    public void setPaidInAdvance(PaidInAdvanceBean paidInAdvance) {
        this.paidInAdvance = paidInAdvance;
    }

    public boolean isIsVariableInstallmentsAllowed() {
        return isVariableInstallmentsAllowed;
    }

    public void setIsVariableInstallmentsAllowed(boolean isVariableInstallmentsAllowed) {
        this.isVariableInstallmentsAllowed = isVariableInstallmentsAllowed;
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

    public double getInternalRateOfReturn() {
        return internalRateOfReturn;
    }

    public void setInternalRateOfReturn(double internalRateOfReturn) {
        this.internalRateOfReturn = internalRateOfReturn;
    }

    public double getEffectiveInterestRate() {
        return effectiveInterestRate;
    }

    public void setEffectiveInterestRate(double effectiveInterestRate) {
        this.effectiveInterestRate = effectiveInterestRate;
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

    public boolean isIsInDuplum() {
        return isInDuplum;
    }

    public void setIsInDuplum(boolean isInDuplum) {
        this.isInDuplum = isInDuplum;
    }

    public String getOriginChannel() {
        return originChannel;
    }

    public void setOriginChannel(String originChannel) {
        this.originChannel = originChannel;
    }

    public int getOfficeId() {
        return officeId;
    }

    public void setOfficeId(int officeId) {
        this.officeId = officeId;
    }

    public String getOfficeName() {
        return officeName;
    }

    public void setOfficeName(String officeName) {
        this.officeName = officeName;
    }

    public boolean isStopApplyingPenalty() {
        return stopApplyingPenalty;
    }

    public void setStopApplyingPenalty(boolean stopApplyingPenalty) {
        this.stopApplyingPenalty = stopApplyingPenalty;
    }

    public int getInstallmentAmountInMultiplesOf() {
        return installmentAmountInMultiplesOf;
    }

    public void setInstallmentAmountInMultiplesOf(int installmentAmountInMultiplesOf) {
        this.installmentAmountInMultiplesOf = installmentAmountInMultiplesOf;
    }

    public boolean isRecalculateInterestOnArrears() {
        return recalculateInterestOnArrears;
    }

    public void setRecalculateInterestOnArrears(boolean recalculateInterestOnArrears) {
        this.recalculateInterestOnArrears = recalculateInterestOnArrears;
    }

    public boolean isSyncInterestChargedFromDateWithActualDisbursementDate() {
        return syncInterestChargedFromDateWithActualDisbursementDate;
    }

    public void setSyncInterestChargedFromDateWithActualDisbursementDate(boolean syncInterestChargedFromDateWithActualDisbursementDate) {
        this.syncInterestChargedFromDateWithActualDisbursementDate = syncInterestChargedFromDateWithActualDisbursementDate;
    }

    public boolean isSpreadGracePeriodInterestOverRemainingPeriods() {
        return spreadGracePeriodInterestOverRemainingPeriods;
    }

    public void setSpreadGracePeriodInterestOverRemainingPeriods(boolean spreadGracePeriodInterestOverRemainingPeriods) {
        this.spreadGracePeriodInterestOverRemainingPeriods = spreadGracePeriodInterestOverRemainingPeriods;
    }

    public List<Integer> getExpectedFirstRepaymentOnDate() {
        return expectedFirstRepaymentOnDate;
    }

    public void setExpectedFirstRepaymentOnDate(List<Integer> expectedFirstRepaymentOnDate) {
        this.expectedFirstRepaymentOnDate = expectedFirstRepaymentOnDate;
    }

    public List<?> getOverdueCharges() {
        return overdueCharges;
    }

    public void setOverdueCharges(List<?> overdueCharges) {
        this.overdueCharges = overdueCharges;
    }

    public static class StatusBean {
        /**
         * id : 600
         * code : loanStatusType.closed.obligations.met
         * value : Closed (obligations met)
         * pendingApproval : false
         * waitingForDisbursal : false
         * active : false
         * restructured : false
         * closedObligationsMet : true
         * closedWrittenOff : false
         * closedRescheduled : false
         * closed : true
         * overpaid : false
         */

        private int id;
        private String code;
        private String value;
        private boolean pendingApproval;
        private boolean waitingForDisbursal;
        private boolean active;
        private boolean restructured;
        private boolean closedObligationsMet;
        private boolean closedWrittenOff;
        private boolean closedRescheduled;
        private boolean closed;
        private boolean overpaid;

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

        public boolean isPendingApproval() {
            return pendingApproval;
        }

        public void setPendingApproval(boolean pendingApproval) {
            this.pendingApproval = pendingApproval;
        }

        public boolean isWaitingForDisbursal() {
            return waitingForDisbursal;
        }

        public void setWaitingForDisbursal(boolean waitingForDisbursal) {
            this.waitingForDisbursal = waitingForDisbursal;
        }

        public boolean isActive() {
            return active;
        }

        public void setActive(boolean active) {
            this.active = active;
        }

        public boolean isRestructured() {
            return restructured;
        }

        public void setRestructured(boolean restructured) {
            this.restructured = restructured;
        }

        public boolean isClosedObligationsMet() {
            return closedObligationsMet;
        }

        public void setClosedObligationsMet(boolean closedObligationsMet) {
            this.closedObligationsMet = closedObligationsMet;
        }

        public boolean isClosedWrittenOff() {
            return closedWrittenOff;
        }

        public void setClosedWrittenOff(boolean closedWrittenOff) {
            this.closedWrittenOff = closedWrittenOff;
        }

        public boolean isClosedRescheduled() {
            return closedRescheduled;
        }

        public void setClosedRescheduled(boolean closedRescheduled) {
            this.closedRescheduled = closedRescheduled;
        }

        public boolean isClosed() {
            return closed;
        }

        public void setClosed(boolean closed) {
            this.closed = closed;
        }

        public boolean isOverpaid() {
            return overpaid;
        }

        public void setOverpaid(boolean overpaid) {
            this.overpaid = overpaid;
        }
    }

    public static class LoanTypeBean {
        /**
         * id : 1
         * code : accountType.individual
         * value : Individual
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

    public static class TaxOnIncomeBean {
        /**
         * id : 0
         */

        private int id;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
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

    public static class TermPeriodFrequencyTypeBean {
        /**
         * id : 2
         * code : termFrequency.periodFrequencyType.months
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
         * id : 1
         * code : interestCalculationPeriodType.same.as.repayment.period
         * value : Same as repayment period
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

    public static class TimelineBean {
        /**
         * submittedOnDate : [2016,1,7]
         * submittedByUsername : musoni
         * submittedByFirstname : App
         * submittedByLastname : Administrator
         * approvedOnDate : [2016,1,7]
         * approvedByUsername : musoni
         * approvedByFirstname : App
         * approvedByLastname : Administrator
         * expectedDisbursementDate : [2016,1,7]
         * actualDisbursementDate : [2016,1,7]
         * disbursedByUsername : musoni
         * disbursedByFirstname : App
         * disbursedByLastname : Administrator
         * closedOnDate : [2016,4,7]
         * closedByUsername : DISABLED_4_DELETED_jona
         * closedByFirstname : Jonathan
         * closedByLastname : Kimanthi
         * expectedMaturityDate : [2016,4,6]
         */

        private String submittedByUsername;
        private String submittedByFirstname;
        private String submittedByLastname;
        private String approvedByUsername;
        private String approvedByFirstname;
        private String approvedByLastname;
        private String disbursedByUsername;
        private String disbursedByFirstname;
        private String disbursedByLastname;
        private String closedByUsername;
        private String closedByFirstname;
        private String closedByLastname;
        private List<Integer> submittedOnDate;
        private List<Integer> approvedOnDate;
        private List<Integer> expectedDisbursementDate;
        private List<Integer> actualDisbursementDate;
        private List<Integer> closedOnDate;
        private List<Integer> expectedMaturityDate;

        public String getSubmittedByUsername() {
            return submittedByUsername;
        }

        public void setSubmittedByUsername(String submittedByUsername) {
            this.submittedByUsername = submittedByUsername;
        }

        public String getSubmittedByFirstname() {
            return submittedByFirstname;
        }

        public void setSubmittedByFirstname(String submittedByFirstname) {
            this.submittedByFirstname = submittedByFirstname;
        }

        public String getSubmittedByLastname() {
            return submittedByLastname;
        }

        public void setSubmittedByLastname(String submittedByLastname) {
            this.submittedByLastname = submittedByLastname;
        }

        public String getApprovedByUsername() {
            return approvedByUsername;
        }

        public void setApprovedByUsername(String approvedByUsername) {
            this.approvedByUsername = approvedByUsername;
        }

        public String getApprovedByFirstname() {
            return approvedByFirstname;
        }

        public void setApprovedByFirstname(String approvedByFirstname) {
            this.approvedByFirstname = approvedByFirstname;
        }

        public String getApprovedByLastname() {
            return approvedByLastname;
        }

        public void setApprovedByLastname(String approvedByLastname) {
            this.approvedByLastname = approvedByLastname;
        }

        public String getDisbursedByUsername() {
            return disbursedByUsername;
        }

        public void setDisbursedByUsername(String disbursedByUsername) {
            this.disbursedByUsername = disbursedByUsername;
        }

        public String getDisbursedByFirstname() {
            return disbursedByFirstname;
        }

        public void setDisbursedByFirstname(String disbursedByFirstname) {
            this.disbursedByFirstname = disbursedByFirstname;
        }

        public String getDisbursedByLastname() {
            return disbursedByLastname;
        }

        public void setDisbursedByLastname(String disbursedByLastname) {
            this.disbursedByLastname = disbursedByLastname;
        }

        public String getClosedByUsername() {
            return closedByUsername;
        }

        public void setClosedByUsername(String closedByUsername) {
            this.closedByUsername = closedByUsername;
        }

        public String getClosedByFirstname() {
            return closedByFirstname;
        }

        public void setClosedByFirstname(String closedByFirstname) {
            this.closedByFirstname = closedByFirstname;
        }

        public String getClosedByLastname() {
            return closedByLastname;
        }

        public void setClosedByLastname(String closedByLastname) {
            this.closedByLastname = closedByLastname;
        }

        public List<Integer> getSubmittedOnDate() {
            return submittedOnDate;
        }

        public void setSubmittedOnDate(List<Integer> submittedOnDate) {
            this.submittedOnDate = submittedOnDate;
        }

        public List<Integer> getApprovedOnDate() {
            return approvedOnDate;
        }

        public void setApprovedOnDate(List<Integer> approvedOnDate) {
            this.approvedOnDate = approvedOnDate;
        }

        public List<Integer> getExpectedDisbursementDate() {
            return expectedDisbursementDate;
        }

        public void setExpectedDisbursementDate(List<Integer> expectedDisbursementDate) {
            this.expectedDisbursementDate = expectedDisbursementDate;
        }

        public List<Integer> getActualDisbursementDate() {
            return actualDisbursementDate;
        }

        public void setActualDisbursementDate(List<Integer> actualDisbursementDate) {
            this.actualDisbursementDate = actualDisbursementDate;
        }

        public List<Integer> getClosedOnDate() {
            return closedOnDate;
        }

        public void setClosedOnDate(List<Integer> closedOnDate) {
            this.closedOnDate = closedOnDate;
        }

        public List<Integer> getExpectedMaturityDate() {
            return expectedMaturityDate;
        }

        public void setExpectedMaturityDate(List<Integer> expectedMaturityDate) {
            this.expectedMaturityDate = expectedMaturityDate;
        }
    }

    public static class SummaryBean {
        /**
         * currency : {"code":"KES","name":"Kenyan Shilling","decimalPlaces":2,"inMultiplesOf":1,"displaySymbol":"KSh","nameCode":"currency.KES","displayLabel":"Kenyan Shilling (KSh)"}
         * principalDisbursed : 15400.0
         * principalPaid : 15400.0
         * principalWrittenOff : 0.0
         * principalOutstanding : 0.0
         * principalOverdue : 0
         * interestCharged : 1848.0
         * interestTax : 0.0
         * interestChargedTaxInclusive : 1848.0
         * interestPaid : 1848.0
         * interestWaived : 0.0
         * interestWrittenOff : 0.0
         * interestOutstanding : 0.0
         * interestOverdue : 0
         * feeChargesCharged : 0.0
         * taxOnFeeCharges : 0.0
         * feeChargesChargedTaxInclusive : 0.0
         * feeChargesDueAtDisbursementCharged : 0.0
         * feeChargesPaid : 0.0
         * feeChargesWaived : 0.0
         * feeChargesWrittenOff : 0.0
         * feeChargesOutstanding : 0.0
         * feeChargesOverdue : 0
         * penaltyChargesCharged : 0.0
         * taxOnPenaltyCharges : 0.0
         * penaltyChargesChargedTaxInclusive : 0.0
         * penaltyChargesPaid : 0.0
         * penaltyChargesWaived : 0.0
         * penaltyChargesWrittenOff : 0.0
         * penaltyChargesOutstanding : 0.0
         * penaltyChargesOverdue : 0
         * totalExpectedRepayment : 17248.0
         * totalRepayment : 17248.0
         * totalExpectedCostOfLoan : 1848.0
         * totalCostOfLoan : 1848.0
         * totalWaived : 0.0
         * totalWrittenOff : 0.0
         * totalRecovered : 0
         * totalOutstanding : 0.0
         * totalOverdue : 0
         */

        private CurrencyBeanX currency;
        private double principalDisbursed;
        private double principalPaid;
        private double principalWrittenOff;
        private double principalOutstanding;
        private int principalOverdue;
        private double interestCharged;
        private double interestTax;
        private double interestChargedTaxInclusive;
        private double interestPaid;
        private double interestWaived;
        private double interestWrittenOff;
        private double interestOutstanding;
        private int interestOverdue;
        private double feeChargesCharged;
        private double taxOnFeeCharges;
        private double feeChargesChargedTaxInclusive;
        private double feeChargesDueAtDisbursementCharged;
        private double feeChargesPaid;
        private double feeChargesWaived;
        private double feeChargesWrittenOff;
        private double feeChargesOutstanding;
        private int feeChargesOverdue;
        private double penaltyChargesCharged;
        private double taxOnPenaltyCharges;
        private double penaltyChargesChargedTaxInclusive;
        private double penaltyChargesPaid;
        private double penaltyChargesWaived;
        private double penaltyChargesWrittenOff;
        private double penaltyChargesOutstanding;
        private int penaltyChargesOverdue;
        private double totalExpectedRepayment;
        private double totalRepayment;
        private double totalExpectedCostOfLoan;
        private double totalCostOfLoan;
        private double totalWaived;
        private double totalWrittenOff;
        private int totalRecovered;
        private double totalOutstanding;
        private int totalOverdue;

        public CurrencyBeanX getCurrency() {
            return currency;
        }

        public void setCurrency(CurrencyBeanX currency) {
            this.currency = currency;
        }

        public double getPrincipalDisbursed() {
            return principalDisbursed;
        }

        public void setPrincipalDisbursed(double principalDisbursed) {
            this.principalDisbursed = principalDisbursed;
        }

        public double getPrincipalPaid() {
            return principalPaid;
        }

        public void setPrincipalPaid(double principalPaid) {
            this.principalPaid = principalPaid;
        }

        public double getPrincipalWrittenOff() {
            return principalWrittenOff;
        }

        public void setPrincipalWrittenOff(double principalWrittenOff) {
            this.principalWrittenOff = principalWrittenOff;
        }

        public double getPrincipalOutstanding() {
            return principalOutstanding;
        }

        public void setPrincipalOutstanding(double principalOutstanding) {
            this.principalOutstanding = principalOutstanding;
        }

        public int getPrincipalOverdue() {
            return principalOverdue;
        }

        public void setPrincipalOverdue(int principalOverdue) {
            this.principalOverdue = principalOverdue;
        }

        public double getInterestCharged() {
            return interestCharged;
        }

        public void setInterestCharged(double interestCharged) {
            this.interestCharged = interestCharged;
        }

        public double getInterestTax() {
            return interestTax;
        }

        public void setInterestTax(double interestTax) {
            this.interestTax = interestTax;
        }

        public double getInterestChargedTaxInclusive() {
            return interestChargedTaxInclusive;
        }

        public void setInterestChargedTaxInclusive(double interestChargedTaxInclusive) {
            this.interestChargedTaxInclusive = interestChargedTaxInclusive;
        }

        public double getInterestPaid() {
            return interestPaid;
        }

        public void setInterestPaid(double interestPaid) {
            this.interestPaid = interestPaid;
        }

        public double getInterestWaived() {
            return interestWaived;
        }

        public void setInterestWaived(double interestWaived) {
            this.interestWaived = interestWaived;
        }

        public double getInterestWrittenOff() {
            return interestWrittenOff;
        }

        public void setInterestWrittenOff(double interestWrittenOff) {
            this.interestWrittenOff = interestWrittenOff;
        }

        public double getInterestOutstanding() {
            return interestOutstanding;
        }

        public void setInterestOutstanding(double interestOutstanding) {
            this.interestOutstanding = interestOutstanding;
        }

        public int getInterestOverdue() {
            return interestOverdue;
        }

        public void setInterestOverdue(int interestOverdue) {
            this.interestOverdue = interestOverdue;
        }

        public double getFeeChargesCharged() {
            return feeChargesCharged;
        }

        public void setFeeChargesCharged(double feeChargesCharged) {
            this.feeChargesCharged = feeChargesCharged;
        }

        public double getTaxOnFeeCharges() {
            return taxOnFeeCharges;
        }

        public void setTaxOnFeeCharges(double taxOnFeeCharges) {
            this.taxOnFeeCharges = taxOnFeeCharges;
        }

        public double getFeeChargesChargedTaxInclusive() {
            return feeChargesChargedTaxInclusive;
        }

        public void setFeeChargesChargedTaxInclusive(double feeChargesChargedTaxInclusive) {
            this.feeChargesChargedTaxInclusive = feeChargesChargedTaxInclusive;
        }

        public double getFeeChargesDueAtDisbursementCharged() {
            return feeChargesDueAtDisbursementCharged;
        }

        public void setFeeChargesDueAtDisbursementCharged(double feeChargesDueAtDisbursementCharged) {
            this.feeChargesDueAtDisbursementCharged = feeChargesDueAtDisbursementCharged;
        }

        public double getFeeChargesPaid() {
            return feeChargesPaid;
        }

        public void setFeeChargesPaid(double feeChargesPaid) {
            this.feeChargesPaid = feeChargesPaid;
        }

        public double getFeeChargesWaived() {
            return feeChargesWaived;
        }

        public void setFeeChargesWaived(double feeChargesWaived) {
            this.feeChargesWaived = feeChargesWaived;
        }

        public double getFeeChargesWrittenOff() {
            return feeChargesWrittenOff;
        }

        public void setFeeChargesWrittenOff(double feeChargesWrittenOff) {
            this.feeChargesWrittenOff = feeChargesWrittenOff;
        }

        public double getFeeChargesOutstanding() {
            return feeChargesOutstanding;
        }

        public void setFeeChargesOutstanding(double feeChargesOutstanding) {
            this.feeChargesOutstanding = feeChargesOutstanding;
        }

        public int getFeeChargesOverdue() {
            return feeChargesOverdue;
        }

        public void setFeeChargesOverdue(int feeChargesOverdue) {
            this.feeChargesOverdue = feeChargesOverdue;
        }

        public double getPenaltyChargesCharged() {
            return penaltyChargesCharged;
        }

        public void setPenaltyChargesCharged(double penaltyChargesCharged) {
            this.penaltyChargesCharged = penaltyChargesCharged;
        }

        public double getTaxOnPenaltyCharges() {
            return taxOnPenaltyCharges;
        }

        public void setTaxOnPenaltyCharges(double taxOnPenaltyCharges) {
            this.taxOnPenaltyCharges = taxOnPenaltyCharges;
        }

        public double getPenaltyChargesChargedTaxInclusive() {
            return penaltyChargesChargedTaxInclusive;
        }

        public void setPenaltyChargesChargedTaxInclusive(double penaltyChargesChargedTaxInclusive) {
            this.penaltyChargesChargedTaxInclusive = penaltyChargesChargedTaxInclusive;
        }

        public double getPenaltyChargesPaid() {
            return penaltyChargesPaid;
        }

        public void setPenaltyChargesPaid(double penaltyChargesPaid) {
            this.penaltyChargesPaid = penaltyChargesPaid;
        }

        public double getPenaltyChargesWaived() {
            return penaltyChargesWaived;
        }

        public void setPenaltyChargesWaived(double penaltyChargesWaived) {
            this.penaltyChargesWaived = penaltyChargesWaived;
        }

        public double getPenaltyChargesWrittenOff() {
            return penaltyChargesWrittenOff;
        }

        public void setPenaltyChargesWrittenOff(double penaltyChargesWrittenOff) {
            this.penaltyChargesWrittenOff = penaltyChargesWrittenOff;
        }

        public double getPenaltyChargesOutstanding() {
            return penaltyChargesOutstanding;
        }

        public void setPenaltyChargesOutstanding(double penaltyChargesOutstanding) {
            this.penaltyChargesOutstanding = penaltyChargesOutstanding;
        }

        public int getPenaltyChargesOverdue() {
            return penaltyChargesOverdue;
        }

        public void setPenaltyChargesOverdue(int penaltyChargesOverdue) {
            this.penaltyChargesOverdue = penaltyChargesOverdue;
        }

        public double getTotalExpectedRepayment() {
            return totalExpectedRepayment;
        }

        public void setTotalExpectedRepayment(double totalExpectedRepayment) {
            this.totalExpectedRepayment = totalExpectedRepayment;
        }

        public double getTotalRepayment() {
            return totalRepayment;
        }

        public void setTotalRepayment(double totalRepayment) {
            this.totalRepayment = totalRepayment;
        }

        public double getTotalExpectedCostOfLoan() {
            return totalExpectedCostOfLoan;
        }

        public void setTotalExpectedCostOfLoan(double totalExpectedCostOfLoan) {
            this.totalExpectedCostOfLoan = totalExpectedCostOfLoan;
        }

        public double getTotalCostOfLoan() {
            return totalCostOfLoan;
        }

        public void setTotalCostOfLoan(double totalCostOfLoan) {
            this.totalCostOfLoan = totalCostOfLoan;
        }

        public double getTotalWaived() {
            return totalWaived;
        }

        public void setTotalWaived(double totalWaived) {
            this.totalWaived = totalWaived;
        }

        public double getTotalWrittenOff() {
            return totalWrittenOff;
        }

        public void setTotalWrittenOff(double totalWrittenOff) {
            this.totalWrittenOff = totalWrittenOff;
        }

        public int getTotalRecovered() {
            return totalRecovered;
        }

        public void setTotalRecovered(int totalRecovered) {
            this.totalRecovered = totalRecovered;
        }

        public double getTotalOutstanding() {
            return totalOutstanding;
        }

        public void setTotalOutstanding(double totalOutstanding) {
            this.totalOutstanding = totalOutstanding;
        }

        public int getTotalOverdue() {
            return totalOverdue;
        }

        public void setTotalOverdue(int totalOverdue) {
            this.totalOverdue = totalOverdue;
        }

        public static class CurrencyBeanX {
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

    public static class PaidInAdvanceBean {
        /**
         * paidInAdvance : 0
         */

        private int paidInAdvance;

        public int getPaidInAdvance() {
            return paidInAdvance;
        }

        public void setPaidInAdvance(int paidInAdvance) {
            this.paidInAdvance = paidInAdvance;
        }
    }
}
