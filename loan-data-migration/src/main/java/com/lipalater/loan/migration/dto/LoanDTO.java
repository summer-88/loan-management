package com.lipalater.loan.migration.dto;

import java.util.List;

public class LoanDTO {

    /**
     * repaymentEvery : 1
     * loanProductDescription : Salaried Employee Loan
     * proposedPrincipal : 15400.0
     * interestRatePerPeriod : 4.0
     * officeName : Nairobi HQ
     * expectedFirstRepaymentOnDate : [2016,2,6]
     * loanOfficerId : 3
     * allowPartialPeriodInterestCalcualtion : false
     * canDefineInstallmentAmount : false
     * termFrequency : 3
     * repayPrincipalEvery : 1
     * stopApplyingPenalty : false
     * clientOfficeId : 1
     * clientAccountNo : 0001-0003-1660
     * officeId : 1
     * id : 1
     * isFloatingInterestRate : false
     * loanProductId : 3
     * inArrears : false
     * originChannel : HISTORIC
     * numberOfRepayments : 3
     * loanOfficerName : Kemboi, Jean
     * isNPA : false
     * annualInterestRate : 48.0
     * transactionProcessingStrategyId : 1
     * fundName : default loanfund
     * repaymentFrequencyType : {"code":"repaymentFrequency.periodFrequencyType.months","id":2,"value":"Months"}
     * loanProductName : Salary Loan
     * loanCounter : 2
     * loanProductCounter : 2
     * repayInterestEvery : 1
     * status : {"code":"loanStatusType.closed.obligations.met","closedObligationsMet":true,"closedRescheduled":false,"overpaid":false,"waitingForDisbursal":false,"active":false,"closedWrittenOff":false,"closed":true,"restructured":false,"id":600,"value":"Closed (obligations met)","pendingApproval":false}
     * minimumGap : 0
     * loanType : {"code":"accountType.individual","id":1,"value":"Individual"}
     * termPeriodFrequencyType : {"code":"termFrequency.periodFrequencyType.months","id":2,"value":"Months"}
     * maximumGap : 0
     * clientName : Loise Wanjiku
     * internalRateOfReturn : 0.0
     * interestType : {"code":"interestType.flat","id":1,"value":"Flat"}
     * isInterestRecalculationEnabled : false
     * recalculateInterestOnArrears : false
     * syncInterestChargedFromDateWithActualDisbursementDate : false
     * approvedPrincipal : 15400.0
     * transactionProcessingStrategyName : Penalties, Fees, Interest, Principal order
     * principal : 15400.0
     * syncDisbursementWithMeeting : false
     * auditData : {"lastModifiedByUsername":"musoni","lastModifiedOnTimestamp":1536921352,"createdByUsername":"musoni","createdOnTimestamp":1536921352}
     * isLoanProductLinkedToFloatingRate : false
     * accountNo : 000000001
     * subStatusCodeValue : {"isDefault":false,"active":false}
     * isTopup : false
     * currency : {"displaySymbol":"KSh","displayLabel":"Kenyan Shilling (KSh)","code":"KES","decimalPlaces":2,"nameCode":"currency.KES","inMultiplesOf":1,"name":"Kenyan Shilling"}
     * isInDuplum : false
     * amortizationType : {"code":"amortizationType.equal.installments","id":1,"value":"Equal installments"}
     * feeChargesAtDisbursementCharged : 0.0
     * summary : {"totalExpectedRepayment":17248,"totalOutstanding":0,"feeChargesWaived":0,"feeChargesPaid":0,"interestWaived":0,"totalRecovered":0,"penaltyChargesPaid":0,"feeChargesOutstanding":0,"penaltyChargesOverdue":0,"interestOverdue":0,"interestWrittenOff":0,"principalOverdue":0,"penaltyChargesWaived":0,"feeChargesDueAtDisbursementCharged":0,"totalWaived":0,"totalCostOfLoan":1848,"currency":{"displaySymbol":"KSh","displayLabel":"Kenyan Shilling (KSh)","code":"KES","decimalPlaces":2,"nameCode":"currency.KES","inMultiplesOf":1,"name":"Kenyan Shilling"},"interestOutstanding":0,"totalExpectedCostOfLoan":1848,"feeChargesOverdue":0,"interestPaid":1848,"totalRepayment":17248,"feeChargesCharged":0,"principalOutstanding":0,"penaltyChargesOutstanding":0,"feeChargesWrittenOff":0,"principalPaid":15400,"totalWrittenOff":0,"totalOverdue":0,"principalWrittenOff":0,"penaltyChargesCharged":0,"penaltyChargesWrittenOff":0,"principalDisbursed":15400,"interestCharged":1848}
     * interestRateFrequencyType : {"code":"interestRateFrequency.periodFrequencyType.months","id":2,"value":"Per month"}
     * clientId : 1660
     * closureLoanId : 0
     * daysInMonthType : {"code":"DaysInMonthType.actual","id":1,"value":"Actual"}
     * isVariableInstallmentsAllowed : false
     * canUseForTopup : false
     * fundId : 1
     * daysInYearType : {"code":"DaysInYearType.actual","id":1,"value":"Actual"}
     * multiDisburseLoan : false
     * canDisburse : false
     * createStandingInstructionAtDisbursement : false
     * spreadGracePeriodInterestOverRemainingPeriods : false
     * timeline : {"submittedByLastname":"Administrator","approvedByUsername":"musoni","submittedByFirstname":"App","expectedDisbursementDate":[2016,1,7],"submittedByUsername":"musoni","approvedByLastname":"Administrator","disbursedByUsername":"musoni","writeOffByUsername":"DISABLED_4_DELETED_jona","actualDisbursementDate":[2016,1,7],"closedByUsername":"DISABLED_4_DELETED_jona","expectedMaturityDate":[2016,4,6],"writeOffByFirstname":"Jonathan","disbursedByLastname":"Administrator","writeOffByLastname":"Kimanthi","closedByFirstname":"Jonathan","approvedOnDate":[2016,1,7],"closedByLastname":"Kimanthi","approvedByFirstname":"App","submittedOnDate":[2016,1,7],"disbursedByFirstname":"App","closedOnDate":[2016,4,7]}
     * interestCalculationPeriodType : {"code":"interestCalculationPeriodType.same.as.repayment.period","id":1,"value":"Same as repayment period"}
     * effectiveInterestRate : 0.0
     */

    private int repaymentEvery;
    private String loanProductDescription;
    private double proposedPrincipal;
    private double interestRatePerPeriod;
    private String officeName;
    private int loanOfficerId;
    private boolean allowPartialPeriodInterestCalcualtion;
    private boolean canDefineInstallmentAmount;
    private int termFrequency;
    private int repayPrincipalEvery;
    private boolean stopApplyingPenalty;
    private int clientOfficeId;
    private String clientAccountNo;
    private int officeId;
    private int id;
    private boolean isFloatingInterestRate;
    private int loanProductId;
    private boolean inArrears;
    private String originChannel;
    private int numberOfRepayments;
    private String loanOfficerName;
    private boolean isNPA;
    private double annualInterestRate;
    private int transactionProcessingStrategyId;
    private String fundName;
    private RepaymentFrequencyTypeBean repaymentFrequencyType;
    private String loanProductName;
    private int loanCounter;
    private int loanProductCounter;
    private int repayInterestEvery;
    private StatusBean status;
    private int minimumGap;
    private LoanTypeBean loanType;
    private TermPeriodFrequencyTypeBean termPeriodFrequencyType;
    private int maximumGap;
    private String clientName;
    private double internalRateOfReturn;
    private InterestTypeBean interestType;
    private boolean isInterestRecalculationEnabled;
    private boolean recalculateInterestOnArrears;
    private boolean syncInterestChargedFromDateWithActualDisbursementDate;
    private double approvedPrincipal;
    private String transactionProcessingStrategyName;
    private double principal;
    private boolean syncDisbursementWithMeeting;
    private AuditDataBean auditData;
    private boolean isLoanProductLinkedToFloatingRate;
    private String accountNo;
    private SubStatusCodeValueBean subStatusCodeValue;
    private boolean isTopup;
    private CurrencyBean currency;
    private boolean isInDuplum;
    private AmortizationTypeBean amortizationType;
    private double feeChargesAtDisbursementCharged;
    private SummaryBean summary;
    private InterestRateFrequencyTypeBean interestRateFrequencyType;
    private int clientId;
    private int closureLoanId;
    private DaysInMonthTypeBean daysInMonthType;
    private boolean isVariableInstallmentsAllowed;
    private boolean canUseForTopup;
    private int fundId;
    private DaysInYearTypeBean daysInYearType;
    private boolean multiDisburseLoan;
    private boolean canDisburse;
    private boolean createStandingInstructionAtDisbursement;
    private boolean spreadGracePeriodInterestOverRemainingPeriods;
    private TimelineBean timeline;
    private InterestCalculationPeriodTypeBean interestCalculationPeriodType;
    private double effectiveInterestRate;
    private List<Integer> expectedFirstRepaymentOnDate;

    public int getRepaymentEvery() {
        return repaymentEvery;
    }

    public void setRepaymentEvery(int repaymentEvery) {
        this.repaymentEvery = repaymentEvery;
    }

    public String getLoanProductDescription() {
        return loanProductDescription;
    }

    public void setLoanProductDescription(String loanProductDescription) {
        this.loanProductDescription = loanProductDescription;
    }

    public double getProposedPrincipal() {
        return proposedPrincipal;
    }

    public void setProposedPrincipal(double proposedPrincipal) {
        this.proposedPrincipal = proposedPrincipal;
    }

    public double getInterestRatePerPeriod() {
        return interestRatePerPeriod;
    }

    public void setInterestRatePerPeriod(double interestRatePerPeriod) {
        this.interestRatePerPeriod = interestRatePerPeriod;
    }

    public String getOfficeName() {
        return officeName;
    }

    public void setOfficeName(String officeName) {
        this.officeName = officeName;
    }

    public int getLoanOfficerId() {
        return loanOfficerId;
    }

    public void setLoanOfficerId(int loanOfficerId) {
        this.loanOfficerId = loanOfficerId;
    }

    public boolean isAllowPartialPeriodInterestCalcualtion() {
        return allowPartialPeriodInterestCalcualtion;
    }

    public void setAllowPartialPeriodInterestCalcualtion(boolean allowPartialPeriodInterestCalcualtion) {
        this.allowPartialPeriodInterestCalcualtion = allowPartialPeriodInterestCalcualtion;
    }

    public boolean isCanDefineInstallmentAmount() {
        return canDefineInstallmentAmount;
    }

    public void setCanDefineInstallmentAmount(boolean canDefineInstallmentAmount) {
        this.canDefineInstallmentAmount = canDefineInstallmentAmount;
    }

    public int getTermFrequency() {
        return termFrequency;
    }

    public void setTermFrequency(int termFrequency) {
        this.termFrequency = termFrequency;
    }

    public int getRepayPrincipalEvery() {
        return repayPrincipalEvery;
    }

    public void setRepayPrincipalEvery(int repayPrincipalEvery) {
        this.repayPrincipalEvery = repayPrincipalEvery;
    }

    public boolean isStopApplyingPenalty() {
        return stopApplyingPenalty;
    }

    public void setStopApplyingPenalty(boolean stopApplyingPenalty) {
        this.stopApplyingPenalty = stopApplyingPenalty;
    }

    public int getClientOfficeId() {
        return clientOfficeId;
    }

    public void setClientOfficeId(int clientOfficeId) {
        this.clientOfficeId = clientOfficeId;
    }

    public String getClientAccountNo() {
        return clientAccountNo;
    }

    public void setClientAccountNo(String clientAccountNo) {
        this.clientAccountNo = clientAccountNo;
    }

    public int getOfficeId() {
        return officeId;
    }

    public void setOfficeId(int officeId) {
        this.officeId = officeId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isIsFloatingInterestRate() {
        return isFloatingInterestRate;
    }

    public void setIsFloatingInterestRate(boolean isFloatingInterestRate) {
        this.isFloatingInterestRate = isFloatingInterestRate;
    }

    public int getLoanProductId() {
        return loanProductId;
    }

    public void setLoanProductId(int loanProductId) {
        this.loanProductId = loanProductId;
    }

    public boolean isInArrears() {
        return inArrears;
    }

    public void setInArrears(boolean inArrears) {
        this.inArrears = inArrears;
    }

    public String getOriginChannel() {
        return originChannel;
    }

    public void setOriginChannel(String originChannel) {
        this.originChannel = originChannel;
    }

    public int getNumberOfRepayments() {
        return numberOfRepayments;
    }

    public void setNumberOfRepayments(int numberOfRepayments) {
        this.numberOfRepayments = numberOfRepayments;
    }

    public String getLoanOfficerName() {
        return loanOfficerName;
    }

    public void setLoanOfficerName(String loanOfficerName) {
        this.loanOfficerName = loanOfficerName;
    }

    public boolean isIsNPA() {
        return isNPA;
    }

    public void setIsNPA(boolean isNPA) {
        this.isNPA = isNPA;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public void setAnnualInterestRate(double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    public int getTransactionProcessingStrategyId() {
        return transactionProcessingStrategyId;
    }

    public void setTransactionProcessingStrategyId(int transactionProcessingStrategyId) {
        this.transactionProcessingStrategyId = transactionProcessingStrategyId;
    }

    public String getFundName() {
        return fundName;
    }

    public void setFundName(String fundName) {
        this.fundName = fundName;
    }

    public RepaymentFrequencyTypeBean getRepaymentFrequencyType() {
        return repaymentFrequencyType;
    }

    public void setRepaymentFrequencyType(RepaymentFrequencyTypeBean repaymentFrequencyType) {
        this.repaymentFrequencyType = repaymentFrequencyType;
    }

    public String getLoanProductName() {
        return loanProductName;
    }

    public void setLoanProductName(String loanProductName) {
        this.loanProductName = loanProductName;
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

    public int getRepayInterestEvery() {
        return repayInterestEvery;
    }

    public void setRepayInterestEvery(int repayInterestEvery) {
        this.repayInterestEvery = repayInterestEvery;
    }

    public StatusBean getStatus() {
        return status;
    }

    public void setStatus(StatusBean status) {
        this.status = status;
    }

    public int getMinimumGap() {
        return minimumGap;
    }

    public void setMinimumGap(int minimumGap) {
        this.minimumGap = minimumGap;
    }

    public LoanTypeBean getLoanType() {
        return loanType;
    }

    public void setLoanType(LoanTypeBean loanType) {
        this.loanType = loanType;
    }

    public TermPeriodFrequencyTypeBean getTermPeriodFrequencyType() {
        return termPeriodFrequencyType;
    }

    public void setTermPeriodFrequencyType(TermPeriodFrequencyTypeBean termPeriodFrequencyType) {
        this.termPeriodFrequencyType = termPeriodFrequencyType;
    }

    public int getMaximumGap() {
        return maximumGap;
    }

    public void setMaximumGap(int maximumGap) {
        this.maximumGap = maximumGap;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public double getInternalRateOfReturn() {
        return internalRateOfReturn;
    }

    public void setInternalRateOfReturn(double internalRateOfReturn) {
        this.internalRateOfReturn = internalRateOfReturn;
    }

    public InterestTypeBean getInterestType() {
        return interestType;
    }

    public void setInterestType(InterestTypeBean interestType) {
        this.interestType = interestType;
    }

    public boolean isIsInterestRecalculationEnabled() {
        return isInterestRecalculationEnabled;
    }

    public void setIsInterestRecalculationEnabled(boolean isInterestRecalculationEnabled) {
        this.isInterestRecalculationEnabled = isInterestRecalculationEnabled;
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

    public double getApprovedPrincipal() {
        return approvedPrincipal;
    }

    public void setApprovedPrincipal(double approvedPrincipal) {
        this.approvedPrincipal = approvedPrincipal;
    }

    public String getTransactionProcessingStrategyName() {
        return transactionProcessingStrategyName;
    }

    public void setTransactionProcessingStrategyName(String transactionProcessingStrategyName) {
        this.transactionProcessingStrategyName = transactionProcessingStrategyName;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public boolean isSyncDisbursementWithMeeting() {
        return syncDisbursementWithMeeting;
    }

    public void setSyncDisbursementWithMeeting(boolean syncDisbursementWithMeeting) {
        this.syncDisbursementWithMeeting = syncDisbursementWithMeeting;
    }

    public AuditDataBean getAuditData() {
        return auditData;
    }

    public void setAuditData(AuditDataBean auditData) {
        this.auditData = auditData;
    }

    public boolean isIsLoanProductLinkedToFloatingRate() {
        return isLoanProductLinkedToFloatingRate;
    }

    public void setIsLoanProductLinkedToFloatingRate(boolean isLoanProductLinkedToFloatingRate) {
        this.isLoanProductLinkedToFloatingRate = isLoanProductLinkedToFloatingRate;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public SubStatusCodeValueBean getSubStatusCodeValue() {
        return subStatusCodeValue;
    }

    public void setSubStatusCodeValue(SubStatusCodeValueBean subStatusCodeValue) {
        this.subStatusCodeValue = subStatusCodeValue;
    }

    public boolean isIsTopup() {
        return isTopup;
    }

    public void setIsTopup(boolean isTopup) {
        this.isTopup = isTopup;
    }

    public CurrencyBean getCurrency() {
        return currency;
    }

    public void setCurrency(CurrencyBean currency) {
        this.currency = currency;
    }

    public boolean isIsInDuplum() {
        return isInDuplum;
    }

    public void setIsInDuplum(boolean isInDuplum) {
        this.isInDuplum = isInDuplum;
    }

    public AmortizationTypeBean getAmortizationType() {
        return amortizationType;
    }

    public void setAmortizationType(AmortizationTypeBean amortizationType) {
        this.amortizationType = amortizationType;
    }

    public double getFeeChargesAtDisbursementCharged() {
        return feeChargesAtDisbursementCharged;
    }

    public void setFeeChargesAtDisbursementCharged(double feeChargesAtDisbursementCharged) {
        this.feeChargesAtDisbursementCharged = feeChargesAtDisbursementCharged;
    }

    public SummaryBean getSummary() {
        return summary;
    }

    public void setSummary(SummaryBean summary) {
        this.summary = summary;
    }

    public InterestRateFrequencyTypeBean getInterestRateFrequencyType() {
        return interestRateFrequencyType;
    }

    public void setInterestRateFrequencyType(InterestRateFrequencyTypeBean interestRateFrequencyType) {
        this.interestRateFrequencyType = interestRateFrequencyType;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public int getClosureLoanId() {
        return closureLoanId;
    }

    public void setClosureLoanId(int closureLoanId) {
        this.closureLoanId = closureLoanId;
    }

    public DaysInMonthTypeBean getDaysInMonthType() {
        return daysInMonthType;
    }

    public void setDaysInMonthType(DaysInMonthTypeBean daysInMonthType) {
        this.daysInMonthType = daysInMonthType;
    }

    public boolean isIsVariableInstallmentsAllowed() {
        return isVariableInstallmentsAllowed;
    }

    public void setIsVariableInstallmentsAllowed(boolean isVariableInstallmentsAllowed) {
        this.isVariableInstallmentsAllowed = isVariableInstallmentsAllowed;
    }

    public boolean isCanUseForTopup() {
        return canUseForTopup;
    }

    public void setCanUseForTopup(boolean canUseForTopup) {
        this.canUseForTopup = canUseForTopup;
    }

    public int getFundId() {
        return fundId;
    }

    public void setFundId(int fundId) {
        this.fundId = fundId;
    }

    public DaysInYearTypeBean getDaysInYearType() {
        return daysInYearType;
    }

    public void setDaysInYearType(DaysInYearTypeBean daysInYearType) {
        this.daysInYearType = daysInYearType;
    }

    public boolean isMultiDisburseLoan() {
        return multiDisburseLoan;
    }

    public void setMultiDisburseLoan(boolean multiDisburseLoan) {
        this.multiDisburseLoan = multiDisburseLoan;
    }

    public boolean isCanDisburse() {
        return canDisburse;
    }

    public void setCanDisburse(boolean canDisburse) {
        this.canDisburse = canDisburse;
    }

    public boolean isCreateStandingInstructionAtDisbursement() {
        return createStandingInstructionAtDisbursement;
    }

    public void setCreateStandingInstructionAtDisbursement(boolean createStandingInstructionAtDisbursement) {
        this.createStandingInstructionAtDisbursement = createStandingInstructionAtDisbursement;
    }

    public boolean isSpreadGracePeriodInterestOverRemainingPeriods() {
        return spreadGracePeriodInterestOverRemainingPeriods;
    }

    public void setSpreadGracePeriodInterestOverRemainingPeriods(boolean spreadGracePeriodInterestOverRemainingPeriods) {
        this.spreadGracePeriodInterestOverRemainingPeriods = spreadGracePeriodInterestOverRemainingPeriods;
    }

    public TimelineBean getTimeline() {
        return timeline;
    }

    public void setTimeline(TimelineBean timeline) {
        this.timeline = timeline;
    }

    public InterestCalculationPeriodTypeBean getInterestCalculationPeriodType() {
        return interestCalculationPeriodType;
    }

    public void setInterestCalculationPeriodType(InterestCalculationPeriodTypeBean interestCalculationPeriodType) {
        this.interestCalculationPeriodType = interestCalculationPeriodType;
    }

    public double getEffectiveInterestRate() {
        return effectiveInterestRate;
    }

    public void setEffectiveInterestRate(double effectiveInterestRate) {
        this.effectiveInterestRate = effectiveInterestRate;
    }

    public List<Integer> getExpectedFirstRepaymentOnDate() {
        return expectedFirstRepaymentOnDate;
    }

    public void setExpectedFirstRepaymentOnDate(List<Integer> expectedFirstRepaymentOnDate) {
        this.expectedFirstRepaymentOnDate = expectedFirstRepaymentOnDate;
    }

    public static class RepaymentFrequencyTypeBean {
        /**
         * code : repaymentFrequency.periodFrequencyType.months
         * id : 2
         * value : Months
         */

        private String code;
        private int id;
        private String value;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    public static class StatusBean {
        /**
         * code : loanStatusType.closed.obligations.met
         * closedObligationsMet : true
         * closedRescheduled : false
         * overpaid : false
         * waitingForDisbursal : false
         * active : false
         * closedWrittenOff : false
         * closed : true
         * restructured : false
         * id : 600
         * value : Closed (obligations met)
         * pendingApproval : false
         */

        private String code;
        private boolean closedObligationsMet;
        private boolean closedRescheduled;
        private boolean overpaid;
        private boolean waitingForDisbursal;
        private boolean active;
        private boolean closedWrittenOff;
        private boolean closed;
        private boolean restructured;
        private int id;
        private String value;
        private boolean pendingApproval;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public boolean isClosedObligationsMet() {
            return closedObligationsMet;
        }

        public void setClosedObligationsMet(boolean closedObligationsMet) {
            this.closedObligationsMet = closedObligationsMet;
        }

        public boolean isClosedRescheduled() {
            return closedRescheduled;
        }

        public void setClosedRescheduled(boolean closedRescheduled) {
            this.closedRescheduled = closedRescheduled;
        }

        public boolean isOverpaid() {
            return overpaid;
        }

        public void setOverpaid(boolean overpaid) {
            this.overpaid = overpaid;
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

        public boolean isClosedWrittenOff() {
            return closedWrittenOff;
        }

        public void setClosedWrittenOff(boolean closedWrittenOff) {
            this.closedWrittenOff = closedWrittenOff;
        }

        public boolean isClosed() {
            return closed;
        }

        public void setClosed(boolean closed) {
            this.closed = closed;
        }

        public boolean isRestructured() {
            return restructured;
        }

        public void setRestructured(boolean restructured) {
            this.restructured = restructured;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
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
    }

    public static class LoanTypeBean {
        /**
         * code : accountType.individual
         * id : 1
         * value : Individual
         */

        private String code;
        private int id;
        private String value;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    public static class TermPeriodFrequencyTypeBean {
        /**
         * code : termFrequency.periodFrequencyType.months
         * id : 2
         * value : Months
         */

        private String code;
        private int id;
        private String value;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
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
         * code : interestType.flat
         * id : 1
         * value : Flat
         */

        private String code;
        private int id;
        private String value;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    public static class AuditDataBean {
        /**
         * lastModifiedByUsername : musoni
         * lastModifiedOnTimestamp : 1536921352
         * createdByUsername : musoni
         * createdOnTimestamp : 1536921352
         */

        private String lastModifiedByUsername;
        private int lastModifiedOnTimestamp;
        private String createdByUsername;
        private int createdOnTimestamp;

        public String getLastModifiedByUsername() {
            return lastModifiedByUsername;
        }

        public void setLastModifiedByUsername(String lastModifiedByUsername) {
            this.lastModifiedByUsername = lastModifiedByUsername;
        }

        public int getLastModifiedOnTimestamp() {
            return lastModifiedOnTimestamp;
        }

        public void setLastModifiedOnTimestamp(int lastModifiedOnTimestamp) {
            this.lastModifiedOnTimestamp = lastModifiedOnTimestamp;
        }

        public String getCreatedByUsername() {
            return createdByUsername;
        }

        public void setCreatedByUsername(String createdByUsername) {
            this.createdByUsername = createdByUsername;
        }

        public int getCreatedOnTimestamp() {
            return createdOnTimestamp;
        }

        public void setCreatedOnTimestamp(int createdOnTimestamp) {
            this.createdOnTimestamp = createdOnTimestamp;
        }
    }

    public static class SubStatusCodeValueBean {
        /**
         * isDefault : false
         * active : false
         */

        private boolean isDefault;
        private boolean active;

        public boolean isIsDefault() {
            return isDefault;
        }

        public void setIsDefault(boolean isDefault) {
            this.isDefault = isDefault;
        }

        public boolean isActive() {
            return active;
        }

        public void setActive(boolean active) {
            this.active = active;
        }
    }

    public static class CurrencyBean {
        /**
         * displaySymbol : KSh
         * displayLabel : Kenyan Shilling (KSh)
         * code : KES
         * decimalPlaces : 2
         * nameCode : currency.KES
         * inMultiplesOf : 1
         * name : Kenyan Shilling
         */

        private String displaySymbol;
        private String displayLabel;
        private String code;
        private int decimalPlaces;
        private String nameCode;
        private int inMultiplesOf;
        private String name;

        public String getDisplaySymbol() {
            return displaySymbol;
        }

        public void setDisplaySymbol(String displaySymbol) {
            this.displaySymbol = displaySymbol;
        }

        public String getDisplayLabel() {
            return displayLabel;
        }

        public void setDisplayLabel(String displayLabel) {
            this.displayLabel = displayLabel;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public int getDecimalPlaces() {
            return decimalPlaces;
        }

        public void setDecimalPlaces(int decimalPlaces) {
            this.decimalPlaces = decimalPlaces;
        }

        public String getNameCode() {
            return nameCode;
        }

        public void setNameCode(String nameCode) {
            this.nameCode = nameCode;
        }

        public int getInMultiplesOf() {
            return inMultiplesOf;
        }

        public void setInMultiplesOf(int inMultiplesOf) {
            this.inMultiplesOf = inMultiplesOf;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    public static class AmortizationTypeBean {
        /**
         * code : amortizationType.equal.installments
         * id : 1
         * value : Equal installments
         */

        private String code;
        private int id;
        private String value;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    public static class SummaryBean {
        /**
         * totalExpectedRepayment : 17248.0
         * totalOutstanding : 0.0
         * feeChargesWaived : 0.0
         * feeChargesPaid : 0.0
         * interestWaived : 0.0
         * totalRecovered : 0
         * penaltyChargesPaid : 0.0
         * feeChargesOutstanding : 0.0
         * penaltyChargesOverdue : 0
         * interestOverdue : 0
         * interestWrittenOff : 0.0
         * principalOverdue : 0
         * penaltyChargesWaived : 0.0
         * feeChargesDueAtDisbursementCharged : 0.0
         * totalWaived : 0.0
         * totalCostOfLoan : 1848.0
         * currency : {"displaySymbol":"KSh","displayLabel":"Kenyan Shilling (KSh)","code":"KES","decimalPlaces":2,"nameCode":"currency.KES","inMultiplesOf":1,"name":"Kenyan Shilling"}
         * interestOutstanding : 0.0
         * totalExpectedCostOfLoan : 1848.0
         * feeChargesOverdue : 0
         * interestPaid : 1848.0
         * totalRepayment : 17248.0
         * feeChargesCharged : 0.0
         * principalOutstanding : 0.0
         * penaltyChargesOutstanding : 0.0
         * feeChargesWrittenOff : 0.0
         * principalPaid : 15400.0
         * totalWrittenOff : 0.0
         * totalOverdue : 0
         * principalWrittenOff : 0.0
         * penaltyChargesCharged : 0.0
         * penaltyChargesWrittenOff : 0.0
         * principalDisbursed : 15400.0
         * interestCharged : 1848.0
         */

        private double totalExpectedRepayment;
        private double totalOutstanding;
        private double feeChargesWaived;
        private double feeChargesPaid;
        private double interestWaived;
        private int totalRecovered;
        private double penaltyChargesPaid;
        private double feeChargesOutstanding;
        private int penaltyChargesOverdue;
        private int interestOverdue;
        private double interestWrittenOff;
        private int principalOverdue;
        private double penaltyChargesWaived;
        private double feeChargesDueAtDisbursementCharged;
        private double totalWaived;
        private double totalCostOfLoan;
        private CurrencyBeanX currency;
        private double interestOutstanding;
        private double totalExpectedCostOfLoan;
        private int feeChargesOverdue;
        private double interestPaid;
        private double totalRepayment;
        private double feeChargesCharged;
        private double principalOutstanding;
        private double penaltyChargesOutstanding;
        private double feeChargesWrittenOff;
        private double principalPaid;
        private double totalWrittenOff;
        private int totalOverdue;
        private double principalWrittenOff;
        private double penaltyChargesCharged;
        private double penaltyChargesWrittenOff;
        private double principalDisbursed;
        private double interestCharged;

        public double getTotalExpectedRepayment() {
            return totalExpectedRepayment;
        }

        public void setTotalExpectedRepayment(double totalExpectedRepayment) {
            this.totalExpectedRepayment = totalExpectedRepayment;
        }

        public double getTotalOutstanding() {
            return totalOutstanding;
        }

        public void setTotalOutstanding(double totalOutstanding) {
            this.totalOutstanding = totalOutstanding;
        }

        public double getFeeChargesWaived() {
            return feeChargesWaived;
        }

        public void setFeeChargesWaived(double feeChargesWaived) {
            this.feeChargesWaived = feeChargesWaived;
        }

        public double getFeeChargesPaid() {
            return feeChargesPaid;
        }

        public void setFeeChargesPaid(double feeChargesPaid) {
            this.feeChargesPaid = feeChargesPaid;
        }

        public double getInterestWaived() {
            return interestWaived;
        }

        public void setInterestWaived(double interestWaived) {
            this.interestWaived = interestWaived;
        }

        public int getTotalRecovered() {
            return totalRecovered;
        }

        public void setTotalRecovered(int totalRecovered) {
            this.totalRecovered = totalRecovered;
        }

        public double getPenaltyChargesPaid() {
            return penaltyChargesPaid;
        }

        public void setPenaltyChargesPaid(double penaltyChargesPaid) {
            this.penaltyChargesPaid = penaltyChargesPaid;
        }

        public double getFeeChargesOutstanding() {
            return feeChargesOutstanding;
        }

        public void setFeeChargesOutstanding(double feeChargesOutstanding) {
            this.feeChargesOutstanding = feeChargesOutstanding;
        }

        public int getPenaltyChargesOverdue() {
            return penaltyChargesOverdue;
        }

        public void setPenaltyChargesOverdue(int penaltyChargesOverdue) {
            this.penaltyChargesOverdue = penaltyChargesOverdue;
        }

        public int getInterestOverdue() {
            return interestOverdue;
        }

        public void setInterestOverdue(int interestOverdue) {
            this.interestOverdue = interestOverdue;
        }

        public double getInterestWrittenOff() {
            return interestWrittenOff;
        }

        public void setInterestWrittenOff(double interestWrittenOff) {
            this.interestWrittenOff = interestWrittenOff;
        }

        public int getPrincipalOverdue() {
            return principalOverdue;
        }

        public void setPrincipalOverdue(int principalOverdue) {
            this.principalOverdue = principalOverdue;
        }

        public double getPenaltyChargesWaived() {
            return penaltyChargesWaived;
        }

        public void setPenaltyChargesWaived(double penaltyChargesWaived) {
            this.penaltyChargesWaived = penaltyChargesWaived;
        }

        public double getFeeChargesDueAtDisbursementCharged() {
            return feeChargesDueAtDisbursementCharged;
        }

        public void setFeeChargesDueAtDisbursementCharged(double feeChargesDueAtDisbursementCharged) {
            this.feeChargesDueAtDisbursementCharged = feeChargesDueAtDisbursementCharged;
        }

        public double getTotalWaived() {
            return totalWaived;
        }

        public void setTotalWaived(double totalWaived) {
            this.totalWaived = totalWaived;
        }

        public double getTotalCostOfLoan() {
            return totalCostOfLoan;
        }

        public void setTotalCostOfLoan(double totalCostOfLoan) {
            this.totalCostOfLoan = totalCostOfLoan;
        }

        public CurrencyBeanX getCurrency() {
            return currency;
        }

        public void setCurrency(CurrencyBeanX currency) {
            this.currency = currency;
        }

        public double getInterestOutstanding() {
            return interestOutstanding;
        }

        public void setInterestOutstanding(double interestOutstanding) {
            this.interestOutstanding = interestOutstanding;
        }

        public double getTotalExpectedCostOfLoan() {
            return totalExpectedCostOfLoan;
        }

        public void setTotalExpectedCostOfLoan(double totalExpectedCostOfLoan) {
            this.totalExpectedCostOfLoan = totalExpectedCostOfLoan;
        }

        public int getFeeChargesOverdue() {
            return feeChargesOverdue;
        }

        public void setFeeChargesOverdue(int feeChargesOverdue) {
            this.feeChargesOverdue = feeChargesOverdue;
        }

        public double getInterestPaid() {
            return interestPaid;
        }

        public void setInterestPaid(double interestPaid) {
            this.interestPaid = interestPaid;
        }

        public double getTotalRepayment() {
            return totalRepayment;
        }

        public void setTotalRepayment(double totalRepayment) {
            this.totalRepayment = totalRepayment;
        }

        public double getFeeChargesCharged() {
            return feeChargesCharged;
        }

        public void setFeeChargesCharged(double feeChargesCharged) {
            this.feeChargesCharged = feeChargesCharged;
        }

        public double getPrincipalOutstanding() {
            return principalOutstanding;
        }

        public void setPrincipalOutstanding(double principalOutstanding) {
            this.principalOutstanding = principalOutstanding;
        }

        public double getPenaltyChargesOutstanding() {
            return penaltyChargesOutstanding;
        }

        public void setPenaltyChargesOutstanding(double penaltyChargesOutstanding) {
            this.penaltyChargesOutstanding = penaltyChargesOutstanding;
        }

        public double getFeeChargesWrittenOff() {
            return feeChargesWrittenOff;
        }

        public void setFeeChargesWrittenOff(double feeChargesWrittenOff) {
            this.feeChargesWrittenOff = feeChargesWrittenOff;
        }

        public double getPrincipalPaid() {
            return principalPaid;
        }

        public void setPrincipalPaid(double principalPaid) {
            this.principalPaid = principalPaid;
        }

        public double getTotalWrittenOff() {
            return totalWrittenOff;
        }

        public void setTotalWrittenOff(double totalWrittenOff) {
            this.totalWrittenOff = totalWrittenOff;
        }

        public int getTotalOverdue() {
            return totalOverdue;
        }

        public void setTotalOverdue(int totalOverdue) {
            this.totalOverdue = totalOverdue;
        }

        public double getPrincipalWrittenOff() {
            return principalWrittenOff;
        }

        public void setPrincipalWrittenOff(double principalWrittenOff) {
            this.principalWrittenOff = principalWrittenOff;
        }

        public double getPenaltyChargesCharged() {
            return penaltyChargesCharged;
        }

        public void setPenaltyChargesCharged(double penaltyChargesCharged) {
            this.penaltyChargesCharged = penaltyChargesCharged;
        }

        public double getPenaltyChargesWrittenOff() {
            return penaltyChargesWrittenOff;
        }

        public void setPenaltyChargesWrittenOff(double penaltyChargesWrittenOff) {
            this.penaltyChargesWrittenOff = penaltyChargesWrittenOff;
        }

        public double getPrincipalDisbursed() {
            return principalDisbursed;
        }

        public void setPrincipalDisbursed(double principalDisbursed) {
            this.principalDisbursed = principalDisbursed;
        }

        public double getInterestCharged() {
            return interestCharged;
        }

        public void setInterestCharged(double interestCharged) {
            this.interestCharged = interestCharged;
        }

        public static class CurrencyBeanX {
            /**
             * displaySymbol : KSh
             * displayLabel : Kenyan Shilling (KSh)
             * code : KES
             * decimalPlaces : 2
             * nameCode : currency.KES
             * inMultiplesOf : 1
             * name : Kenyan Shilling
             */

            private String displaySymbol;
            private String displayLabel;
            private String code;
            private int decimalPlaces;
            private String nameCode;
            private int inMultiplesOf;
            private String name;

            public String getDisplaySymbol() {
                return displaySymbol;
            }

            public void setDisplaySymbol(String displaySymbol) {
                this.displaySymbol = displaySymbol;
            }

            public String getDisplayLabel() {
                return displayLabel;
            }

            public void setDisplayLabel(String displayLabel) {
                this.displayLabel = displayLabel;
            }

            public String getCode() {
                return code;
            }

            public void setCode(String code) {
                this.code = code;
            }

            public int getDecimalPlaces() {
                return decimalPlaces;
            }

            public void setDecimalPlaces(int decimalPlaces) {
                this.decimalPlaces = decimalPlaces;
            }

            public String getNameCode() {
                return nameCode;
            }

            public void setNameCode(String nameCode) {
                this.nameCode = nameCode;
            }

            public int getInMultiplesOf() {
                return inMultiplesOf;
            }

            public void setInMultiplesOf(int inMultiplesOf) {
                this.inMultiplesOf = inMultiplesOf;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }
        }
    }

    public static class InterestRateFrequencyTypeBean {
        /**
         * code : interestRateFrequency.periodFrequencyType.months
         * id : 2
         * value : Per month
         */

        private String code;
        private int id;
        private String value;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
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
         * code : DaysInMonthType.actual
         * id : 1
         * value : Actual
         */

        private String code;
        private int id;
        private String value;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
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
         * code : DaysInYearType.actual
         * id : 1
         * value : Actual
         */

        private String code;
        private int id;
        private String value;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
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
         * submittedByLastname : Administrator
         * approvedByUsername : musoni
         * submittedByFirstname : App
         * expectedDisbursementDate : [2016,1,7]
         * submittedByUsername : musoni
         * approvedByLastname : Administrator
         * disbursedByUsername : musoni
         * writeOffByUsername : DISABLED_4_DELETED_jona
         * actualDisbursementDate : [2016,1,7]
         * closedByUsername : DISABLED_4_DELETED_jona
         * expectedMaturityDate : [2016,4,6]
         * writeOffByFirstname : Jonathan
         * disbursedByLastname : Administrator
         * writeOffByLastname : Kimanthi
         * closedByFirstname : Jonathan
         * approvedOnDate : [2016,1,7]
         * closedByLastname : Kimanthi
         * approvedByFirstname : App
         * submittedOnDate : [2016,1,7]
         * disbursedByFirstname : App
         * closedOnDate : [2016,4,7]
         */

        private String submittedByLastname;
        private String approvedByUsername;
        private String submittedByFirstname;
        private String submittedByUsername;
        private String approvedByLastname;
        private String disbursedByUsername;
        private String writeOffByUsername;
        private String closedByUsername;
        private String writeOffByFirstname;
        private String disbursedByLastname;
        private String writeOffByLastname;
        private String closedByFirstname;
        private String closedByLastname;
        private String approvedByFirstname;
        private String disbursedByFirstname;
        private List<Integer> expectedDisbursementDate;
        private List<Integer> actualDisbursementDate;
        private List<Integer> expectedMaturityDate;
        private List<Integer> approvedOnDate;
        private List<Integer> submittedOnDate;
        private List<Integer> closedOnDate;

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

        public String getSubmittedByFirstname() {
            return submittedByFirstname;
        }

        public void setSubmittedByFirstname(String submittedByFirstname) {
            this.submittedByFirstname = submittedByFirstname;
        }

        public String getSubmittedByUsername() {
            return submittedByUsername;
        }

        public void setSubmittedByUsername(String submittedByUsername) {
            this.submittedByUsername = submittedByUsername;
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

        public String getWriteOffByUsername() {
            return writeOffByUsername;
        }

        public void setWriteOffByUsername(String writeOffByUsername) {
            this.writeOffByUsername = writeOffByUsername;
        }

        public String getClosedByUsername() {
            return closedByUsername;
        }

        public void setClosedByUsername(String closedByUsername) {
            this.closedByUsername = closedByUsername;
        }

        public String getWriteOffByFirstname() {
            return writeOffByFirstname;
        }

        public void setWriteOffByFirstname(String writeOffByFirstname) {
            this.writeOffByFirstname = writeOffByFirstname;
        }

        public String getDisbursedByLastname() {
            return disbursedByLastname;
        }

        public void setDisbursedByLastname(String disbursedByLastname) {
            this.disbursedByLastname = disbursedByLastname;
        }

        public String getWriteOffByLastname() {
            return writeOffByLastname;
        }

        public void setWriteOffByLastname(String writeOffByLastname) {
            this.writeOffByLastname = writeOffByLastname;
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

        public String getApprovedByFirstname() {
            return approvedByFirstname;
        }

        public void setApprovedByFirstname(String approvedByFirstname) {
            this.approvedByFirstname = approvedByFirstname;
        }

        public String getDisbursedByFirstname() {
            return disbursedByFirstname;
        }

        public void setDisbursedByFirstname(String disbursedByFirstname) {
            this.disbursedByFirstname = disbursedByFirstname;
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

        public List<Integer> getExpectedMaturityDate() {
            return expectedMaturityDate;
        }

        public void setExpectedMaturityDate(List<Integer> expectedMaturityDate) {
            this.expectedMaturityDate = expectedMaturityDate;
        }

        public List<Integer> getApprovedOnDate() {
            return approvedOnDate;
        }

        public void setApprovedOnDate(List<Integer> approvedOnDate) {
            this.approvedOnDate = approvedOnDate;
        }

        public List<Integer> getSubmittedOnDate() {
            return submittedOnDate;
        }

        public void setSubmittedOnDate(List<Integer> submittedOnDate) {
            this.submittedOnDate = submittedOnDate;
        }

        public List<Integer> getClosedOnDate() {
            return closedOnDate;
        }

        public void setClosedOnDate(List<Integer> closedOnDate) {
            this.closedOnDate = closedOnDate;
        }
    }

    public static class InterestCalculationPeriodTypeBean {
        /**
         * code : interestCalculationPeriodType.same.as.repayment.period
         * id : 1
         * value : Same as repayment period
         */

        private String code;
        private int id;
        private String value;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }
}
