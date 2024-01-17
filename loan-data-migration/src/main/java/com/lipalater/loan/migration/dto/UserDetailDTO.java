package com.lipalater.loan.migration.dto;

import java.util.List;

public class UserDetailDTO {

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
     * mfa : {"enabled":false,"registered":false,"codeExpired":true}
     * officeId : 1
     * officeName : Nairobi HQ
     * availableRoles : [{"id":1,"name":"Super user","description":"This role provides all application permissions.","disabled":false,"systemDefined":true},{"id":2,"name":"MMT","description":"System defined role for MMT API user. The role grants access to the fineract API from the MMT API.","disabled":false,"systemDefined":true},{"id":3,"name":"Default App User","description":"Role for Musoni App Users","disabled":false,"systemDefined":false},{"id":4,"name":"ClientFacingApp","description":"Customer","disabled":false,"systemDefined":false},{"id":6,"name":"External Users","description":"External parties who require access to our system data. ","disabled":false,"systemDefined":false},{"id":7,"name":"Internal Users","description":"Read only access on loan and client reports. ","disabled":false,"systemDefined":false},{"id":10,"name":"Analyst","description":"Analysis of loan and client reports. ","disabled":false,"systemDefined":false},{"id":11,"name":"Sales - Access to Reporting","description":"Designated to the Head of Sales. Access to non-accounting reporting and can edit system user forms for loan processing. ","disabled":false,"systemDefined":false},{"id":12,"name":"Business Development","description":"Access to Loan & Client Reports for sales reporting","disabled":false,"systemDefined":false},{"id":13,"name":"Senior Accountant","description":"Journal Entries, Financial Reporting, Receivables Posting & Reconciliation. Approval of Journal Entries and Outgoing fund transfers.","disabled":false,"systemDefined":false},{"id":14,"name":"Tech","description":"Permissions to all features for API Integrations with the exception of creating and editing users (staff on the system)","disabled":false,"systemDefined":false},{"id":15,"name":"Head of Collections","description":"View client and loan reports. Approve loan repayments and loan rescheduling. Additional access to Financial Loan Provisioning Report.","disabled":false,"systemDefined":false},{"id":16,"name":"Office Admin","description":"Ability to view clients, loans and repayment schedules.","disabled":false,"systemDefined":false},{"id":17,"name":"Senior Credit Analyst","description":"Ability to pull reports, perform data exports.","disabled":false,"systemDefined":false},{"id":18,"name":"Product Manager","description":"To test product capabilities and functionalities","disabled":false,"systemDefined":false},{"id":19,"name":"Read Only","description":"System defined Read Only role","disabled":false,"systemDefined":true},{"id":20,"name":"Finance leadership","description":"All client and loan related information","disabled":false,"systemDefined":false}]
     * selectedRoles : [{"id":8,"name":"Accountant","description":"Journal Entries, Financial Reporting, Receivables Posting & Reconciliation","disabled":false,"systemDefined":false},{"id":9,"name":"Collections Officer","description":"View loan and client details. Read and download access to client and loan reports. Loan reschedule requests and loan transaction statements. ","disabled":false,"systemDefined":false},{"id":5,"name":"Customer Relations Officer","description":"Creation & Registration of new clients. Loan account creation and processing. ","disabled":false,"systemDefined":false}]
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
    private MfaBean mfa;
    private int officeId;
    private String officeName;
    private List<AvailableRolesBean> availableRoles;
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

    public MfaBean getMfa() {
        return mfa;
    }

    public void setMfa(MfaBean mfa) {
        this.mfa = mfa;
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

    public List<AvailableRolesBean> getAvailableRoles() {
        return availableRoles;
    }

    public void setAvailableRoles(List<AvailableRolesBean> availableRoles) {
        this.availableRoles = availableRoles;
    }

    public List<SelectedRolesBean> getSelectedRoles() {
        return selectedRoles;
    }

    public void setSelectedRoles(List<SelectedRolesBean> selectedRoles) {
        this.selectedRoles = selectedRoles;
    }

    public static class MfaBean {
        /**
         * enabled : false
         * registered : false
         * codeExpired : true
         */

        private boolean enabled;
        private boolean registered;
        private boolean codeExpired;

        public boolean isEnabled() {
            return enabled;
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public boolean isRegistered() {
            return registered;
        }

        public void setRegistered(boolean registered) {
            this.registered = registered;
        }

        public boolean isCodeExpired() {
            return codeExpired;
        }

        public void setCodeExpired(boolean codeExpired) {
            this.codeExpired = codeExpired;
        }
    }

    public static class AvailableRolesBean {
        /**
         * id : 1
         * name : Super user
         * description : This role provides all application permissions.
         * disabled : false
         * systemDefined : true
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

    public static class SelectedRolesBean {
        /**
         * id : 8
         * name : Accountant
         * description : Journal Entries, Financial Reporting, Receivables Posting & Reconciliation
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
