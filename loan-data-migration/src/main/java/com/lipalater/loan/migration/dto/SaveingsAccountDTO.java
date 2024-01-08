package com.lipalater.loan.migration.dto;

import java.util.List;

public class SaveingsAccountDTO {

    private String officeName;
    private String clientName;
    private int savingsProductId;
    private boolean allowOverdraft;
    private String fieldOfficerName;
    private int nominalAnnualInterestRate;
    private String savingsProductName;
    private boolean calculateInterestDuringDormancy;
    private AuditDataBean auditData;
    private int officeId;
    private String accountNo;
    private InterestCalculationTypeBean interestCalculationType;
    private CurrencyBean currency;
    private int id;
    private boolean withdrawalLock;
    private boolean withdrawalFeeForTransfers;
    private SummaryBean summary;
    private String originChannel;
    private int clientId;
    private InterestCompoundingPeriodTypeBean interestCompoundingPeriodType;
    private int fieldOfficerId;
    private InterestCalculationDaysInYearTypeBean interestCalculationDaysInYearType;
    private boolean enforceMinRequiredBalance;
    private boolean depositLock;
    private boolean isDormancyTrackingActive;
    private SubStatusBean subStatus;
    private boolean withHoldTax;
    private TimelineBean timeline;
    private InterestPostingPeriodTypeBean interestPostingPeriodType;
    private DepositTypeBean depositType;
    private StatusBean status;
    private List<Integer> lastActivityDate;

    public String getOfficeName() {
        return officeName;
    }

    public void setOfficeName(String officeName) {
        this.officeName = officeName;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public int getSavingsProductId() {
        return savingsProductId;
    }

    public void setSavingsProductId(int savingsProductId) {
        this.savingsProductId = savingsProductId;
    }

    public boolean isAllowOverdraft() {
        return allowOverdraft;
    }

    public void setAllowOverdraft(boolean allowOverdraft) {
        this.allowOverdraft = allowOverdraft;
    }

    public String getFieldOfficerName() {
        return fieldOfficerName;
    }

    public void setFieldOfficerName(String fieldOfficerName) {
        this.fieldOfficerName = fieldOfficerName;
    }

    public int getNominalAnnualInterestRate() {
        return nominalAnnualInterestRate;
    }

    public void setNominalAnnualInterestRate(int nominalAnnualInterestRate) {
        this.nominalAnnualInterestRate = nominalAnnualInterestRate;
    }

    public String getSavingsProductName() {
        return savingsProductName;
    }

    public void setSavingsProductName(String savingsProductName) {
        this.savingsProductName = savingsProductName;
    }

    public boolean isCalculateInterestDuringDormancy() {
        return calculateInterestDuringDormancy;
    }

    public void setCalculateInterestDuringDormancy(boolean calculateInterestDuringDormancy) {
        this.calculateInterestDuringDormancy = calculateInterestDuringDormancy;
    }

    public AuditDataBean getAuditData() {
        return auditData;
    }

    public void setAuditData(AuditDataBean auditData) {
        this.auditData = auditData;
    }

    public int getOfficeId() {
        return officeId;
    }

    public void setOfficeId(int officeId) {
        this.officeId = officeId;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public InterestCalculationTypeBean getInterestCalculationType() {
        return interestCalculationType;
    }

    public void setInterestCalculationType(InterestCalculationTypeBean interestCalculationType) {
        this.interestCalculationType = interestCalculationType;
    }

    public CurrencyBean getCurrency() {
        return currency;
    }

    public void setCurrency(CurrencyBean currency) {
        this.currency = currency;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isWithdrawalLock() {
        return withdrawalLock;
    }

    public void setWithdrawalLock(boolean withdrawalLock) {
        this.withdrawalLock = withdrawalLock;
    }

    public boolean isWithdrawalFeeForTransfers() {
        return withdrawalFeeForTransfers;
    }

    public void setWithdrawalFeeForTransfers(boolean withdrawalFeeForTransfers) {
        this.withdrawalFeeForTransfers = withdrawalFeeForTransfers;
    }

    public SummaryBean getSummary() {
        return summary;
    }

    public void setSummary(SummaryBean summary) {
        this.summary = summary;
    }

    public String getOriginChannel() {
        return originChannel;
    }

    public void setOriginChannel(String originChannel) {
        this.originChannel = originChannel;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public InterestCompoundingPeriodTypeBean getInterestCompoundingPeriodType() {
        return interestCompoundingPeriodType;
    }

    public void setInterestCompoundingPeriodType(InterestCompoundingPeriodTypeBean interestCompoundingPeriodType) {
        this.interestCompoundingPeriodType = interestCompoundingPeriodType;
    }

    public int getFieldOfficerId() {
        return fieldOfficerId;
    }

    public void setFieldOfficerId(int fieldOfficerId) {
        this.fieldOfficerId = fieldOfficerId;
    }

    public InterestCalculationDaysInYearTypeBean getInterestCalculationDaysInYearType() {
        return interestCalculationDaysInYearType;
    }

    public void setInterestCalculationDaysInYearType(InterestCalculationDaysInYearTypeBean interestCalculationDaysInYearType) {
        this.interestCalculationDaysInYearType = interestCalculationDaysInYearType;
    }

    public boolean isEnforceMinRequiredBalance() {
        return enforceMinRequiredBalance;
    }

    public void setEnforceMinRequiredBalance(boolean enforceMinRequiredBalance) {
        this.enforceMinRequiredBalance = enforceMinRequiredBalance;
    }

    public boolean isDepositLock() {
        return depositLock;
    }

    public void setDepositLock(boolean depositLock) {
        this.depositLock = depositLock;
    }

    public boolean isIsDormancyTrackingActive() {
        return isDormancyTrackingActive;
    }

    public void setIsDormancyTrackingActive(boolean isDormancyTrackingActive) {
        this.isDormancyTrackingActive = isDormancyTrackingActive;
    }

    public SubStatusBean getSubStatus() {
        return subStatus;
    }

    public void setSubStatus(SubStatusBean subStatus) {
        this.subStatus = subStatus;
    }

    public boolean isWithHoldTax() {
        return withHoldTax;
    }

    public void setWithHoldTax(boolean withHoldTax) {
        this.withHoldTax = withHoldTax;
    }

    public TimelineBean getTimeline() {
        return timeline;
    }

    public void setTimeline(TimelineBean timeline) {
        this.timeline = timeline;
    }

    public InterestPostingPeriodTypeBean getInterestPostingPeriodType() {
        return interestPostingPeriodType;
    }

    public void setInterestPostingPeriodType(InterestPostingPeriodTypeBean interestPostingPeriodType) {
        this.interestPostingPeriodType = interestPostingPeriodType;
    }

    public DepositTypeBean getDepositType() {
        return depositType;
    }

    public void setDepositType(DepositTypeBean depositType) {
        this.depositType = depositType;
    }

    public StatusBean getStatus() {
        return status;
    }

    public void setStatus(StatusBean status) {
        this.status = status;
    }

    public List<Integer> getLastActivityDate() {
        return lastActivityDate;
    }

    public void setLastActivityDate(List<Integer> lastActivityDate) {
        this.lastActivityDate = lastActivityDate;
    }

    public static class AuditDataBean {
        /**
         * lastModifiedByUsername : DISABLED_19_DELETED_Robert
         * lastModifiedOnTimestamp : 1590652468
         * createdByUsername : DISABLED_19_DELETED_Robert
         * createdOnTimestamp : 1590652468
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

    public static class InterestCalculationTypeBean {
        /**
         * code : savingsInterestCalculationType.dailybalance
         * id : 1
         * value : Daily Balance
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

    public static class CurrencyBean {
        /**
         * displaySymbol : KSh
         * displayLabel : Kenyan Shilling (KSh)
         * code : KES
         * decimalPlaces : 2
         * nameCode : currency.KES
         * name : Kenyan Shilling
         */

        private String displaySymbol;
        private String displayLabel;
        private String code;
        private int decimalPlaces;
        private String nameCode;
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

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    public static class SummaryBean {
        /**
         * totalOverdraftInterestDerived : 0
         * totalInterestPosted : 0
         * interestNotPosted : 0
         * totalDeposits : 4.4
         * totalWithdrawals : 4.4
         * currency : {"displaySymbol":"KSh","displayLabel":"Kenyan Shilling (KSh)","code":"KES","decimalPlaces":2,"nameCode":"currency.KES","name":"Kenyan Shilling"}
         * accountBalance : 0
         */

        private int totalOverdraftInterestDerived;
        private int totalInterestPosted;
        private int interestNotPosted;
        private double totalDeposits;
        private double totalWithdrawals;
        private CurrencyBeanX currency;
        private int accountBalance;

        public int getTotalOverdraftInterestDerived() {
            return totalOverdraftInterestDerived;
        }

        public void setTotalOverdraftInterestDerived(int totalOverdraftInterestDerived) {
            this.totalOverdraftInterestDerived = totalOverdraftInterestDerived;
        }

        public int getTotalInterestPosted() {
            return totalInterestPosted;
        }

        public void setTotalInterestPosted(int totalInterestPosted) {
            this.totalInterestPosted = totalInterestPosted;
        }

        public int getInterestNotPosted() {
            return interestNotPosted;
        }

        public void setInterestNotPosted(int interestNotPosted) {
            this.interestNotPosted = interestNotPosted;
        }

        public double getTotalDeposits() {
            return totalDeposits;
        }

        public void setTotalDeposits(double totalDeposits) {
            this.totalDeposits = totalDeposits;
        }

        public double getTotalWithdrawals() {
            return totalWithdrawals;
        }

        public void setTotalWithdrawals(double totalWithdrawals) {
            this.totalWithdrawals = totalWithdrawals;
        }

        public CurrencyBeanX getCurrency() {
            return currency;
        }

        public void setCurrency(CurrencyBeanX currency) {
            this.currency = currency;
        }

        public int getAccountBalance() {
            return accountBalance;
        }

        public void setAccountBalance(int accountBalance) {
            this.accountBalance = accountBalance;
        }

        public static class CurrencyBeanX {
            /**
             * displaySymbol : KSh
             * displayLabel : Kenyan Shilling (KSh)
             * code : KES
             * decimalPlaces : 2
             * nameCode : currency.KES
             * name : Kenyan Shilling
             */

            private String displaySymbol;
            private String displayLabel;
            private String code;
            private int decimalPlaces;
            private String nameCode;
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

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }
        }
    }

    public static class InterestCompoundingPeriodTypeBean {
        /**
         * code : savings.interest.period.savingsCompoundingInterestPeriodType.daily
         * id : 1
         * value : Daily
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

    public static class InterestCalculationDaysInYearTypeBean {
        /**
         * code : savingsInterestCalculationDaysInYearType.days360
         * id : 360
         * value : 360 Days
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

    public static class SubStatusBean {
        /**
         * writeoff : false
         * code : SavingsAccountSubStatusEnum.none
         * inactive : false
         * dormant : false
         * escheat : false
         * id : 0
         * none : true
         * value : None
         */

        private boolean writeoff;
        private String code;
        private boolean inactive;
        private boolean dormant;
        private boolean escheat;
        private int id;
        private boolean none;
        private String value;

        public boolean isWriteoff() {
            return writeoff;
        }

        public void setWriteoff(boolean writeoff) {
            this.writeoff = writeoff;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public boolean isInactive() {
            return inactive;
        }

        public void setInactive(boolean inactive) {
            this.inactive = inactive;
        }

        public boolean isDormant() {
            return dormant;
        }

        public void setDormant(boolean dormant) {
            this.dormant = dormant;
        }

        public boolean isEscheat() {
            return escheat;
        }

        public void setEscheat(boolean escheat) {
            this.escheat = escheat;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public boolean isNone() {
            return none;
        }

        public void setNone(boolean none) {
            this.none = none;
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
         * submittedByLastname : Omwodo
         * approvedByUsername : DISABLED_19_DELETED_Robert
         * submittedByFirstname : Robert
         * submittedByUsername : DISABLED_19_DELETED_Robert
         * approvedByLastname : Omwodo
         * activatedByLastname : Omwodo
         * closedByUsername : LipaLater
         * closedByFirstname : Lipa
         * approvedOnDate : [2020,5,28]
         * activatedByUsername : DISABLED_19_DELETED_Robert
         * closedByLastname : Later
         * approvedByFirstname : Robert
         * activatedOnDate : [2020,5,28]
         * activatedByFirstname : Robert
         * submittedOnDate : [2020,5,28]
         * closedOnDate : [2021,6,9]
         */

        private String submittedByLastname;
        private String approvedByUsername;
        private String submittedByFirstname;
        private String submittedByUsername;
        private String approvedByLastname;
        private String activatedByLastname;
        private String closedByUsername;
        private String closedByFirstname;
        private String activatedByUsername;
        private String closedByLastname;
        private String approvedByFirstname;
        private String activatedByFirstname;
        private List<Integer> approvedOnDate;
        private List<Integer> activatedOnDate;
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

        public String getActivatedByLastname() {
            return activatedByLastname;
        }

        public void setActivatedByLastname(String activatedByLastname) {
            this.activatedByLastname = activatedByLastname;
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

        public String getActivatedByUsername() {
            return activatedByUsername;
        }

        public void setActivatedByUsername(String activatedByUsername) {
            this.activatedByUsername = activatedByUsername;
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

        public String getActivatedByFirstname() {
            return activatedByFirstname;
        }

        public void setActivatedByFirstname(String activatedByFirstname) {
            this.activatedByFirstname = activatedByFirstname;
        }

        public List<Integer> getApprovedOnDate() {
            return approvedOnDate;
        }

        public void setApprovedOnDate(List<Integer> approvedOnDate) {
            this.approvedOnDate = approvedOnDate;
        }

        public List<Integer> getActivatedOnDate() {
            return activatedOnDate;
        }

        public void setActivatedOnDate(List<Integer> activatedOnDate) {
            this.activatedOnDate = activatedOnDate;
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

    public static class InterestPostingPeriodTypeBean {
        /**
         * code : savings.interest.posting.period.savingsPostingInterestPeriodType.monthly
         * id : 4
         * value : Monthly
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

    public static class DepositTypeBean {
        /**
         * code : depositAccountType.savingsDeposit
         * id : 100
         * value : Savings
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
         * transferOnHold : false
         * code : savingsAccountStatusType.closed
         * rejected : false
         * transferInProgress : false
         * submittedAndPendingApproval : false
         * active : false
         * approved : false
         * prematureClosed : false
         * closed : true
         * matured : false
         * id : 600
         * withdrawnByApplicant : false
         * value : Closed
         */

        private boolean transferOnHold;
        private String code;
        private boolean rejected;
        private boolean transferInProgress;
        private boolean submittedAndPendingApproval;
        private boolean active;
        private boolean approved;
        private boolean prematureClosed;
        private boolean closed;
        private boolean matured;
        private int id;
        private boolean withdrawnByApplicant;
        private String value;

        public boolean isTransferOnHold() {
            return transferOnHold;
        }

        public void setTransferOnHold(boolean transferOnHold) {
            this.transferOnHold = transferOnHold;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public boolean isRejected() {
            return rejected;
        }

        public void setRejected(boolean rejected) {
            this.rejected = rejected;
        }

        public boolean isTransferInProgress() {
            return transferInProgress;
        }

        public void setTransferInProgress(boolean transferInProgress) {
            this.transferInProgress = transferInProgress;
        }

        public boolean isSubmittedAndPendingApproval() {
            return submittedAndPendingApproval;
        }

        public void setSubmittedAndPendingApproval(boolean submittedAndPendingApproval) {
            this.submittedAndPendingApproval = submittedAndPendingApproval;
        }

        public boolean isActive() {
            return active;
        }

        public void setActive(boolean active) {
            this.active = active;
        }

        public boolean isApproved() {
            return approved;
        }

        public void setApproved(boolean approved) {
            this.approved = approved;
        }

        public boolean isPrematureClosed() {
            return prematureClosed;
        }

        public void setPrematureClosed(boolean prematureClosed) {
            this.prematureClosed = prematureClosed;
        }

        public boolean isClosed() {
            return closed;
        }

        public void setClosed(boolean closed) {
            this.closed = closed;
        }

        public boolean isMatured() {
            return matured;
        }

        public void setMatured(boolean matured) {
            this.matured = matured;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public boolean isWithdrawnByApplicant() {
            return withdrawnByApplicant;
        }

        public void setWithdrawnByApplicant(boolean withdrawnByApplicant) {
            this.withdrawnByApplicant = withdrawnByApplicant;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }
}
