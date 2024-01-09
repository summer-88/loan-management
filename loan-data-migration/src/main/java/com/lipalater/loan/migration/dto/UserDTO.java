package com.lipalater.loan.migration.dto;

import java.util.List;

public class UserDTO {

    /**
     * id : 179
     * username : Adewole
     * firstname : Adewole
     * lastname : Ajibaye
     * email : adewole@lipalater.ng
     * isSelfServiceUser : false
     * systemDefined : false
     * isEnabled : true
     * accountNonLocked : true
     * passwordNeverExpires : false
     * renewPasswordOnNextLogin : false
     * officeId : 1
     * officeName : Nairobi HQ
     * staff : {"id":0,"officeId":1,"officeName":"Nairobi HQ","isLoanOfficer":false,"isActive":false,"userId":179,"tellerId":0}
     * selectedRoles : [{"id":5,"name":"Customer Relations Officer","description":"Creation & Registration of new clients. Loan account creation and processing. ","disabled":false,"systemDefined":false},{"id":8,"name":"Accountant","description":"Journal Entries, Financial Reporting, Receivables Posting & Reconciliation","disabled":false,"systemDefined":false},{"id":9,"name":"Collections Officer","description":"View loan and client details. Read and download access to client and loan reports. Loan reschedule requests and loan transaction statements. ","disabled":false,"systemDefined":false}]
     */

    private int id;
    private String username;
    private String firstname;
    private String lastname;
    private String email;
    private boolean isSelfServiceUser;
    private boolean systemDefined;
    private boolean isEnabled;
    private boolean accountNonLocked;
    private boolean passwordNeverExpires;
    private boolean renewPasswordOnNextLogin;
    private int officeId;
    private String officeName;
    private StaffBean staff;
    private List<SelectedRolesBean> selectedRoles;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isIsSelfServiceUser() {
        return isSelfServiceUser;
    }

    public void setIsSelfServiceUser(boolean isSelfServiceUser) {
        this.isSelfServiceUser = isSelfServiceUser;
    }

    public boolean isSystemDefined() {
        return systemDefined;
    }

    public void setSystemDefined(boolean systemDefined) {
        this.systemDefined = systemDefined;
    }

    public boolean isIsEnabled() {
        return isEnabled;
    }

    public void setIsEnabled(boolean isEnabled) {
        this.isEnabled = isEnabled;
    }

    public boolean isAccountNonLocked() {
        return accountNonLocked;
    }

    public void setAccountNonLocked(boolean accountNonLocked) {
        this.accountNonLocked = accountNonLocked;
    }

    public boolean isPasswordNeverExpires() {
        return passwordNeverExpires;
    }

    public void setPasswordNeverExpires(boolean passwordNeverExpires) {
        this.passwordNeverExpires = passwordNeverExpires;
    }

    public boolean isRenewPasswordOnNextLogin() {
        return renewPasswordOnNextLogin;
    }

    public void setRenewPasswordOnNextLogin(boolean renewPasswordOnNextLogin) {
        this.renewPasswordOnNextLogin = renewPasswordOnNextLogin;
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

    public StaffBean getStaff() {
        return staff;
    }

    public void setStaff(StaffBean staff) {
        this.staff = staff;
    }

    public List<SelectedRolesBean> getSelectedRoles() {
        return selectedRoles;
    }

    public void setSelectedRoles(List<SelectedRolesBean> selectedRoles) {
        this.selectedRoles = selectedRoles;
    }

    public static class StaffBean {
        /**
         * id : 0
         * officeId : 1
         * officeName : Nairobi HQ
         * isLoanOfficer : false
         * isActive : false
         * userId : 179
         * tellerId : 0
         */

        private int id;
        private int officeId;
        private String officeName;
        private boolean isLoanOfficer;
        private boolean isActive;
        private int userId;
        private int tellerId;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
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

        public boolean isIsLoanOfficer() {
            return isLoanOfficer;
        }

        public void setIsLoanOfficer(boolean isLoanOfficer) {
            this.isLoanOfficer = isLoanOfficer;
        }

        public boolean isIsActive() {
            return isActive;
        }

        public void setIsActive(boolean isActive) {
            this.isActive = isActive;
        }

        public int getUserId() {
            return userId;
        }

        public void setUserId(int userId) {
            this.userId = userId;
        }

        public int getTellerId() {
            return tellerId;
        }

        public void setTellerId(int tellerId) {
            this.tellerId = tellerId;
        }
    }

    public static class SelectedRolesBean {
        /**
         * id : 5
         * name : Customer Relations Officer
         * description : Creation & Registration of new clients. Loan account creation and processing.
         * disabled : false
         * systemDefined : false
         */

        private int id;
        private String name;
        private String description;
        private boolean disabled;
        private boolean systemDefined;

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

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public boolean isDisabled() {
            return disabled;
        }

        public void setDisabled(boolean disabled) {
            this.disabled = disabled;
        }

        public boolean isSystemDefined() {
            return systemDefined;
        }

        public void setSystemDefined(boolean systemDefined) {
            this.systemDefined = systemDefined;
        }
    }
}
