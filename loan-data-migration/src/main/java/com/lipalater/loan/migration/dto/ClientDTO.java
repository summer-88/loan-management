package com.lipalater.loan.migration.dto;

import java.util.List;

public class ClientDTO {

    private String officeName;
    private String firstname;
    private GenderBean gender;
    private String countryIsoCode;
    private String displayName;
    private String emailAddress;
    private ClientTypeBean clientType;
    private AuditDataBean auditData;
    private int officeId;
    private String accountNo;
    private String staffName;
    private int id;
    private String originChannel;
    private boolean isStaff;
    private String externalId;
    private boolean active;
    private String middlename;
    private ClientClassificationBean clientClassification;
    private String mobileNo;
    private SubStatusBean subStatus;
    private String lastname;
    private ClientNonPersonDetailsBean clientNonPersonDetails;
    private TimelineBean timeline;
    private RejectionReasonBean rejectionReason;
    private int staffId;
    private StatusBean status;
    private List<GroupsBean> groups;
    private List<Integer> dateOfBirth;
    private List<?> tags;
    private List<Integer> activationDate;

    public String getOfficeName() {
        return officeName;
    }

    public void setOfficeName(String officeName) {
        this.officeName = officeName;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public GenderBean getGender() {
        return gender;
    }

    public void setGender(GenderBean gender) {
        this.gender = gender;
    }

    public String getCountryIsoCode() {
        return countryIsoCode;
    }

    public void setCountryIsoCode(String countryIsoCode) {
        this.countryIsoCode = countryIsoCode;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public ClientTypeBean getClientType() {
        return clientType;
    }

    public void setClientType(ClientTypeBean clientType) {
        this.clientType = clientType;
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

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getOriginChannel() {
        return originChannel;
    }

    public void setOriginChannel(String originChannel) {
        this.originChannel = originChannel;
    }

    public boolean isIsStaff() {
        return isStaff;
    }

    public void setIsStaff(boolean isStaff) {
        this.isStaff = isStaff;
    }

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getMiddlename() {
        return middlename;
    }

    public void setMiddlename(String middlename) {
        this.middlename = middlename;
    }

    public ClientClassificationBean getClientClassification() {
        return clientClassification;
    }

    public void setClientClassification(ClientClassificationBean clientClassification) {
        this.clientClassification = clientClassification;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public SubStatusBean getSubStatus() {
        return subStatus;
    }

    public void setSubStatus(SubStatusBean subStatus) {
        this.subStatus = subStatus;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public ClientNonPersonDetailsBean getClientNonPersonDetails() {
        return clientNonPersonDetails;
    }

    public void setClientNonPersonDetails(ClientNonPersonDetailsBean clientNonPersonDetails) {
        this.clientNonPersonDetails = clientNonPersonDetails;
    }

    public TimelineBean getTimeline() {
        return timeline;
    }

    public void setTimeline(TimelineBean timeline) {
        this.timeline = timeline;
    }

    public RejectionReasonBean getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(RejectionReasonBean rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    public int getStaffId() {
        return staffId;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public StatusBean getStatus() {
        return status;
    }

    public void setStatus(StatusBean status) {
        this.status = status;
    }

    public List<GroupsBean> getGroups() {
        return groups;
    }

    public void setGroups(List<GroupsBean> groups) {
        this.groups = groups;
    }

    public List<Integer> getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(List<Integer> dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public List<?> getTags() {
        return tags;
    }

    public void setTags(List<?> tags) {
        this.tags = tags;
    }

    public List<Integer> getActivationDate() {
        return activationDate;
    }

    public void setActivationDate(List<Integer> activationDate) {
        this.activationDate = activationDate;
    }

    public static class GenderBean {
        /**
         * isDefault : false
         * name : Female
         * active : true
         * id : 219
         */

        private boolean isDefault;
        private String name;
        private boolean active;
        private int id;

        public boolean isIsDefault() {
            return isDefault;
        }

        public void setIsDefault(boolean isDefault) {
            this.isDefault = isDefault;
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

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }
    }

    public static class ClientTypeBean {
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

    public static class AuditDataBean {
        /**
         * lastModifiedByUsername : musoni
         * lastModifiedOnTimestamp : 1623369600
         * createdByUsername : DISABLED_3_DELETED_purity
         * createdOnTimestamp : 1512086400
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

    public static class ClientClassificationBean {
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

    public static class SubStatusBean {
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

    public static class ClientNonPersonDetailsBean {
        /**
         * constitution : {"isDefault":false,"active":false}
         * mainBusinessLine : {"isDefault":false,"active":false}
         */

        private ConstitutionBean constitution;
        private MainBusinessLineBean mainBusinessLine;

        public ConstitutionBean getConstitution() {
            return constitution;
        }

        public void setConstitution(ConstitutionBean constitution) {
            this.constitution = constitution;
        }

        public MainBusinessLineBean getMainBusinessLine() {
            return mainBusinessLine;
        }

        public void setMainBusinessLine(MainBusinessLineBean mainBusinessLine) {
            this.mainBusinessLine = mainBusinessLine;
        }

        public static class ConstitutionBean {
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

        public static class MainBusinessLineBean {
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
    }

    public static class TimelineBean {
        /**
         * submittedByLastname : Maina
         * submittedByFirstname : Purity
         * submittedByUsername : DISABLED_3_DELETED_purity
         * closedByFirstname : App
         * activatedByUsername : DISABLED_3_DELETED_purity
         * activatedByLastname : Maina
         * closedByLastname : Administrator
         * activatedOnDate : [2017,12,1]
         * activatedByFirstname : Purity
         * submittedOnDate : [2017,12,1]
         * closedOnDate : [2021,6,11]
         * closedByUsername : musoni
         */

        private String submittedByLastname;
        private String submittedByFirstname;
        private String submittedByUsername;
        private String closedByFirstname;
        private String activatedByUsername;
        private String activatedByLastname;
        private String closedByLastname;
        private String activatedByFirstname;
        private String closedByUsername;
        private List<Integer> activatedOnDate;
        private List<Integer> submittedOnDate;
        private List<Integer> closedOnDate;

        public String getSubmittedByLastname() {
            return submittedByLastname;
        }

        public void setSubmittedByLastname(String submittedByLastname) {
            this.submittedByLastname = submittedByLastname;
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

        public String getActivatedByLastname() {
            return activatedByLastname;
        }

        public void setActivatedByLastname(String activatedByLastname) {
            this.activatedByLastname = activatedByLastname;
        }

        public String getClosedByLastname() {
            return closedByLastname;
        }

        public void setClosedByLastname(String closedByLastname) {
            this.closedByLastname = closedByLastname;
        }

        public String getActivatedByFirstname() {
            return activatedByFirstname;
        }

        public void setActivatedByFirstname(String activatedByFirstname) {
            this.activatedByFirstname = activatedByFirstname;
        }

        public String getClosedByUsername() {
            return closedByUsername;
        }

        public void setClosedByUsername(String closedByUsername) {
            this.closedByUsername = closedByUsername;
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

    public static class RejectionReasonBean {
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

    public static class StatusBean {
        /**
         * code : clientStatusType.closed
         * id : 600
         * value : Closed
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

    public static class GroupsBean {
    }
}
