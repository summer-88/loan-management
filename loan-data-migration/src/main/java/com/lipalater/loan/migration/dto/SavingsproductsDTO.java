package com.lipalater.loan.migration.dto;

public class SavingsproductsDTO {

    /**
     * id : 1
     * name : Loan Overpayments
     * shortName : LOP
     * description : Savings account to manage client loan overpayments
     * currency : {"code":"KES","name":"Kenyan Shilling","decimalPlaces":2,"displaySymbol":"KSh","nameCode":"currency.KES","displayLabel":"Kenyan Shilling (KSh)"}
     * nominalAnnualInterestRate : 0
     * interestCompoundingPeriodType : {"id":1,"code":"savings.interest.period.savingsCompoundingInterestPeriodType.daily","value":"Daily"}
     * interestPostingPeriodType : {"id":4,"code":"savings.interest.posting.period.savingsPostingInterestPeriodType.monthly","value":"Monthly"}
     * interestCalculationType : {"id":1,"code":"savingsInterestCalculationType.dailybalance","value":"Daily Balance"}
     * interestCalculationDaysInYearType : {"id":360,"code":"savingsInterestCalculationDaysInYearType.days360","value":"360 Days"}
     * withdrawalFeeForTransfers : false
     * allowOverdraft : false
     * minRequiredBalance : 0
     * enforceMinRequiredBalance : false
     * status : savingsProduct.active
     * productGroup : {"id":361,"name":"Individual Savings","hierarchy":".361.","type":"SAVING"}
     * accountingRule : {"id":1,"code":"accountingRuleType.none","value":"NONE"}
     * withHoldTax : false
     * isDormancyTrackingActive : false
     * stopInterestIfDormant : false
     * enableWithdrawalNotice : false
     * minimumNegativeBalance : -1500
     * maximumPositiveBalance : 1500
     * calculateInterestDuringDormancy : true
     */

    private int id;
    private String name;
    private String shortName;
    private String description;
    private CurrencyBean currency;
    private int nominalAnnualInterestRate;
    private InterestCompoundingPeriodTypeBean interestCompoundingPeriodType;
    private InterestPostingPeriodTypeBean interestPostingPeriodType;
    private InterestCalculationTypeBean interestCalculationType;
    private InterestCalculationDaysInYearTypeBean interestCalculationDaysInYearType;
    private boolean withdrawalFeeForTransfers;
    private boolean allowOverdraft;
    private int minRequiredBalance;
    private boolean enforceMinRequiredBalance;
    private String status;
    private ProductGroupBean productGroup;
    private AccountingRuleBean accountingRule;
    private boolean withHoldTax;
    private boolean isDormancyTrackingActive;
    private boolean stopInterestIfDormant;
    private boolean enableWithdrawalNotice;
    private int minimumNegativeBalance;
    private int maximumPositiveBalance;
    private boolean calculateInterestDuringDormancy;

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

    public CurrencyBean getCurrency() {
        return currency;
    }

    public void setCurrency(CurrencyBean currency) {
        this.currency = currency;
    }

    public int getNominalAnnualInterestRate() {
        return nominalAnnualInterestRate;
    }

    public void setNominalAnnualInterestRate(int nominalAnnualInterestRate) {
        this.nominalAnnualInterestRate = nominalAnnualInterestRate;
    }

    public InterestCompoundingPeriodTypeBean getInterestCompoundingPeriodType() {
        return interestCompoundingPeriodType;
    }

    public void setInterestCompoundingPeriodType(InterestCompoundingPeriodTypeBean interestCompoundingPeriodType) {
        this.interestCompoundingPeriodType = interestCompoundingPeriodType;
    }

    public InterestPostingPeriodTypeBean getInterestPostingPeriodType() {
        return interestPostingPeriodType;
    }

    public void setInterestPostingPeriodType(InterestPostingPeriodTypeBean interestPostingPeriodType) {
        this.interestPostingPeriodType = interestPostingPeriodType;
    }

    public InterestCalculationTypeBean getInterestCalculationType() {
        return interestCalculationType;
    }

    public void setInterestCalculationType(InterestCalculationTypeBean interestCalculationType) {
        this.interestCalculationType = interestCalculationType;
    }

    public InterestCalculationDaysInYearTypeBean getInterestCalculationDaysInYearType() {
        return interestCalculationDaysInYearType;
    }

    public void setInterestCalculationDaysInYearType(InterestCalculationDaysInYearTypeBean interestCalculationDaysInYearType) {
        this.interestCalculationDaysInYearType = interestCalculationDaysInYearType;
    }

    public boolean isWithdrawalFeeForTransfers() {
        return withdrawalFeeForTransfers;
    }

    public void setWithdrawalFeeForTransfers(boolean withdrawalFeeForTransfers) {
        this.withdrawalFeeForTransfers = withdrawalFeeForTransfers;
    }

    public boolean isAllowOverdraft() {
        return allowOverdraft;
    }

    public void setAllowOverdraft(boolean allowOverdraft) {
        this.allowOverdraft = allowOverdraft;
    }

    public int getMinRequiredBalance() {
        return minRequiredBalance;
    }

    public void setMinRequiredBalance(int minRequiredBalance) {
        this.minRequiredBalance = minRequiredBalance;
    }

    public boolean isEnforceMinRequiredBalance() {
        return enforceMinRequiredBalance;
    }

    public void setEnforceMinRequiredBalance(boolean enforceMinRequiredBalance) {
        this.enforceMinRequiredBalance = enforceMinRequiredBalance;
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

    public AccountingRuleBean getAccountingRule() {
        return accountingRule;
    }

    public void setAccountingRule(AccountingRuleBean accountingRule) {
        this.accountingRule = accountingRule;
    }

    public boolean isWithHoldTax() {
        return withHoldTax;
    }

    public void setWithHoldTax(boolean withHoldTax) {
        this.withHoldTax = withHoldTax;
    }

    public boolean isIsDormancyTrackingActive() {
        return isDormancyTrackingActive;
    }

    public void setIsDormancyTrackingActive(boolean isDormancyTrackingActive) {
        this.isDormancyTrackingActive = isDormancyTrackingActive;
    }

    public boolean isStopInterestIfDormant() {
        return stopInterestIfDormant;
    }

    public void setStopInterestIfDormant(boolean stopInterestIfDormant) {
        this.stopInterestIfDormant = stopInterestIfDormant;
    }

    public boolean isEnableWithdrawalNotice() {
        return enableWithdrawalNotice;
    }

    public void setEnableWithdrawalNotice(boolean enableWithdrawalNotice) {
        this.enableWithdrawalNotice = enableWithdrawalNotice;
    }

    public int getMinimumNegativeBalance() {
        return minimumNegativeBalance;
    }

    public void setMinimumNegativeBalance(int minimumNegativeBalance) {
        this.minimumNegativeBalance = minimumNegativeBalance;
    }

    public int getMaximumPositiveBalance() {
        return maximumPositiveBalance;
    }

    public void setMaximumPositiveBalance(int maximumPositiveBalance) {
        this.maximumPositiveBalance = maximumPositiveBalance;
    }

    public boolean isCalculateInterestDuringDormancy() {
        return calculateInterestDuringDormancy;
    }

    public void setCalculateInterestDuringDormancy(boolean calculateInterestDuringDormancy) {
        this.calculateInterestDuringDormancy = calculateInterestDuringDormancy;
    }

    public static class CurrencyBean {
        /**
         * code : KES
         * name : Kenyan Shilling
         * decimalPlaces : 2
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

    public static class InterestCompoundingPeriodTypeBean {
        /**
         * id : 1
         * code : savings.interest.period.savingsCompoundingInterestPeriodType.daily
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

    public static class InterestPostingPeriodTypeBean {
        /**
         * id : 4
         * code : savings.interest.posting.period.savingsPostingInterestPeriodType.monthly
         * value : Monthly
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

    public static class InterestCalculationTypeBean {
        /**
         * id : 1
         * code : savingsInterestCalculationType.dailybalance
         * value : Daily Balance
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

    public static class InterestCalculationDaysInYearTypeBean {
        /**
         * id : 360
         * code : savingsInterestCalculationDaysInYearType.days360
         * value : 360 Days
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

    public static class ProductGroupBean {
        /**
         * id : 361
         * name : Individual Savings
         * hierarchy : .361.
         * type : SAVING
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

    public static class AccountingRuleBean {
        /**
         * id : 1
         * code : accountingRuleType.none
         * value : NONE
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
