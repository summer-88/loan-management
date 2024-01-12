package com.lipalater.loan.migration.dto;

import java.util.List;

public class AccounttransfersDTO {

    /**
     * id : 117
     * reversed : false
     * currency : {"code":"KES","name":"Kenyan Shilling","decimalPlaces":2,"inMultiplesOf":1,"displaySymbol":"KSh","nameCode":"currency.KES","displayLabel":"Kenyan Shilling (KSh)"}
     * transferAmount : 956
     * transferDate : [2019,6,6]
     * transferDescription : transferred to new loan
     * fromOffice : {"id":4,"name":"Eldoret"}
     * fromClient : {"id":5200,"displayName":"John Mburu","officeId":4,"officeName":"Eldoret","isStaff":false,"tags":[]}
     * fromAccountType : {"id":1,"code":"accountType.loan","value":"Loan Account"}
     * fromAccount : {"id":6048,"accountNo":"000006048"}
     * toOffice : {"id":4,"name":"Eldoret"}
     * toClient : {"id":5200,"displayName":"John Mburu","officeId":4,"officeName":"Eldoret","isStaff":false,"tags":[]}
     * toAccountType : {"id":1,"code":"accountType.loan","value":"Loan Account"}
     * toAccount : {"id":7607,"accountNo":"000007607"}
     */

    private int id;
    private boolean reversed;
    private CurrencyBean currency;
    private int transferAmount;
    private String transferDescription;
    private FromOfficeBean fromOffice;
    private FromClientBean fromClient;
    private FromAccountTypeBean fromAccountType;
    private FromAccountBean fromAccount;
    private ToOfficeBean toOffice;
    private ToClientBean toClient;
    private ToAccountTypeBean toAccountType;
    private ToAccountBean toAccount;
    private List<Integer> transferDate;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isReversed() {
        return reversed;
    }

    public void setReversed(boolean reversed) {
        this.reversed = reversed;
    }

    public CurrencyBean getCurrency() {
        return currency;
    }

    public void setCurrency(CurrencyBean currency) {
        this.currency = currency;
    }

    public int getTransferAmount() {
        return transferAmount;
    }

    public void setTransferAmount(int transferAmount) {
        this.transferAmount = transferAmount;
    }

    public String getTransferDescription() {
        return transferDescription;
    }

    public void setTransferDescription(String transferDescription) {
        this.transferDescription = transferDescription;
    }

    public FromOfficeBean getFromOffice() {
        return fromOffice;
    }

    public void setFromOffice(FromOfficeBean fromOffice) {
        this.fromOffice = fromOffice;
    }

    public FromClientBean getFromClient() {
        return fromClient;
    }

    public void setFromClient(FromClientBean fromClient) {
        this.fromClient = fromClient;
    }

    public FromAccountTypeBean getFromAccountType() {
        return fromAccountType;
    }

    public void setFromAccountType(FromAccountTypeBean fromAccountType) {
        this.fromAccountType = fromAccountType;
    }

    public FromAccountBean getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(FromAccountBean fromAccount) {
        this.fromAccount = fromAccount;
    }

    public ToOfficeBean getToOffice() {
        return toOffice;
    }

    public void setToOffice(ToOfficeBean toOffice) {
        this.toOffice = toOffice;
    }

    public ToClientBean getToClient() {
        return toClient;
    }

    public void setToClient(ToClientBean toClient) {
        this.toClient = toClient;
    }

    public ToAccountTypeBean getToAccountType() {
        return toAccountType;
    }

    public void setToAccountType(ToAccountTypeBean toAccountType) {
        this.toAccountType = toAccountType;
    }

    public ToAccountBean getToAccount() {
        return toAccount;
    }

    public void setToAccount(ToAccountBean toAccount) {
        this.toAccount = toAccount;
    }

    public List<Integer> getTransferDate() {
        return transferDate;
    }

    public void setTransferDate(List<Integer> transferDate) {
        this.transferDate = transferDate;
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

    public static class FromOfficeBean {
        /**
         * id : 4
         * name : Eldoret
         */

        private int id;
        private String name;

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
    }

    public static class FromClientBean {
        /**
         * id : 5200
         * displayName : John Mburu
         * officeId : 4
         * officeName : Eldoret
         * isStaff : false
         * tags : []
         */

        private int id;
        private String displayName;
        private int officeId;
        private String officeName;
        private boolean isStaff;
        private List<?> tags;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getDisplayName() {
            return displayName;
        }

        public void setDisplayName(String displayName) {
            this.displayName = displayName;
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

        public boolean isIsStaff() {
            return isStaff;
        }

        public void setIsStaff(boolean isStaff) {
            this.isStaff = isStaff;
        }

        public List<?> getTags() {
            return tags;
        }

        public void setTags(List<?> tags) {
            this.tags = tags;
        }
    }

    public static class FromAccountTypeBean {
        /**
         * id : 1
         * code : accountType.loan
         * value : Loan Account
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

    public static class FromAccountBean {
        /**
         * id : 6048
         * accountNo : 000006048
         */

        private int id;
        private String accountNo;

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
    }

    public static class ToOfficeBean {
        /**
         * id : 4
         * name : Eldoret
         */

        private int id;
        private String name;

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
    }

    public static class ToClientBean {
        /**
         * id : 5200
         * displayName : John Mburu
         * officeId : 4
         * officeName : Eldoret
         * isStaff : false
         * tags : []
         */

        private int id;
        private String displayName;
        private int officeId;
        private String officeName;
        private boolean isStaff;
        private List<?> tags;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getDisplayName() {
            return displayName;
        }

        public void setDisplayName(String displayName) {
            this.displayName = displayName;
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

        public boolean isIsStaff() {
            return isStaff;
        }

        public void setIsStaff(boolean isStaff) {
            this.isStaff = isStaff;
        }

        public List<?> getTags() {
            return tags;
        }

        public void setTags(List<?> tags) {
            this.tags = tags;
        }
    }

    public static class ToAccountTypeBean {
        /**
         * id : 1
         * code : accountType.loan
         * value : Loan Account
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

    public static class ToAccountBean {
        /**
         * id : 7607
         * accountNo : 000007607
         */

        private int id;
        private String accountNo;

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
    }
}
