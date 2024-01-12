package com.lipalater.loan.migration.dto;

public class GlaccountsDTO {

    /**
     * id : 211
     * name : Loan Interest Income
     * glCode : 1000000
     * disabled : false
     * manualEntriesAllowed : true
     * type : {"id":4,"code":"accountType.income","value":"INCOME"}
     * usage : {"id":2,"code":"accountUsage.header","value":"HEADER"}
     * nameDecorated : Loan Interest Income
     * tagId : {"id":0,"active":false,"isDefault":false}
     * reconciliationEnabled : false
     */

    private int id;
    private String name;
    private String glCode;
    private boolean disabled;
    private boolean manualEntriesAllowed;
    private TypeBean type;
    private UsageBean usage;
    private String nameDecorated;
    private TagIdBean tagId;
    private boolean reconciliationEnabled;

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

    public boolean isDisabled() {
        return disabled;
    }

    public void setDisabled(boolean disabled) {
        this.disabled = disabled;
    }

    public boolean isManualEntriesAllowed() {
        return manualEntriesAllowed;
    }

    public void setManualEntriesAllowed(boolean manualEntriesAllowed) {
        this.manualEntriesAllowed = manualEntriesAllowed;
    }

    public TypeBean getType() {
        return type;
    }

    public void setType(TypeBean type) {
        this.type = type;
    }

    public UsageBean getUsage() {
        return usage;
    }

    public void setUsage(UsageBean usage) {
        this.usage = usage;
    }

    public String getNameDecorated() {
        return nameDecorated;
    }

    public void setNameDecorated(String nameDecorated) {
        this.nameDecorated = nameDecorated;
    }

    public TagIdBean getTagId() {
        return tagId;
    }

    public void setTagId(TagIdBean tagId) {
        this.tagId = tagId;
    }

    public boolean isReconciliationEnabled() {
        return reconciliationEnabled;
    }

    public void setReconciliationEnabled(boolean reconciliationEnabled) {
        this.reconciliationEnabled = reconciliationEnabled;
    }

    public static class TypeBean {
        /**
         * id : 4
         * code : accountType.income
         * value : INCOME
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

    public static class UsageBean {
        /**
         * id : 2
         * code : accountUsage.header
         * value : HEADER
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

    public static class TagIdBean {
        /**
         * id : 0
         * active : false
         * isDefault : false
         */

        private int id;
        private boolean active;
        private boolean isDefault;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public boolean isActive() {
            return active;
        }

        public void setActive(boolean active) {
            this.active = active;
        }

        public boolean isIsDefault() {
            return isDefault;
        }

        public void setIsDefault(boolean isDefault) {
            this.isDefault = isDefault;
        }
    }
}
