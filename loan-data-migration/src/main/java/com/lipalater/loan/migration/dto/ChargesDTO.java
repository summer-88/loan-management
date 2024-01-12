package com.lipalater.loan.migration.dto;

public class ChargesDTO {

    /**
     * id : 1048
     * name : 	Womukoko Timothy
     * active : true
     * penalty : false
     * allowOverride : false
     * currency : {"code":"KES","name":"Kenyan Shilling","decimalPlaces":0,"displaySymbol":"KSh","nameCode":"currency.KES","displayLabel":"Kenyan Shilling (KSh)"}
     * amount : 500
     * chargeTimeType : {"id":1,"code":"chargeTimeType.disbursement","value":"Disbursement"}
     * chargeAppliesTo : {"id":1,"code":"chargeAppliesTo.loan","value":"Loan"}
     * chargeCalculationType : {"id":1,"code":"chargeCalculationType.flat","value":"Flat"}
     * chargePaymentMode : {"id":0,"code":"chargepaymentmode.regular","value":"Regular"}
     */

    private int id;
    private String name;
    private boolean active;
    private boolean penalty;
    private boolean allowOverride;
    private CurrencyBean currency;
    private int amount;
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

    public CurrencyBean getCurrency() {
        return currency;
    }

    public void setCurrency(CurrencyBean currency) {
        this.currency = currency;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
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

    public static class CurrencyBean {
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
         * id : 1
         * code : chargeTimeType.disbursement
         * value : Disbursement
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
