package com.lipalater.loan.migration.dto;

import java.util.List;

public class BlacklistDTO {

    /**
     * note :
     * clientId : 0001-0002-1298
     * documentType : {"isDefault":false,"isDeleted":false,"name":"National ID","description":"","id":2,"isMandatory":true}
     * clientName : Jescah Wilkister Andika
     * documentKey : 24944934
     * timelineData : {"submittedByLastname":"Wamburu","submittedByFirstname":"Peter","submittedByUsername":"DISABLED_16_DELETED_Peter","submittedOnDate":[2019,6,26]}
     * active : true
     * id : 1
     */

    private String note;
    private String clientId;
    private DocumentTypeBean documentType;
    private String clientName;
    private String documentKey;
    private TimelineDataBean timelineData;
    private boolean active;
    private int id;

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public DocumentTypeBean getDocumentType() {
        return documentType;
    }

    public void setDocumentType(DocumentTypeBean documentType) {
        this.documentType = documentType;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getDocumentKey() {
        return documentKey;
    }

    public void setDocumentKey(String documentKey) {
        this.documentKey = documentKey;
    }

    public TimelineDataBean getTimelineData() {
        return timelineData;
    }

    public void setTimelineData(TimelineDataBean timelineData) {
        this.timelineData = timelineData;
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

    public static class DocumentTypeBean {
        /**
         * isDefault : false
         * isDeleted : false
         * name : National ID
         * description :
         * id : 2
         * isMandatory : true
         */

        private boolean isDefault;
        private boolean isDeleted;
        private String name;
        private String description;
        private int id;
        private boolean isMandatory;

        public boolean isIsDefault() {
            return isDefault;
        }

        public void setIsDefault(boolean isDefault) {
            this.isDefault = isDefault;
        }

        public boolean isIsDeleted() {
            return isDeleted;
        }

        public void setIsDeleted(boolean isDeleted) {
            this.isDeleted = isDeleted;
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

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public boolean isIsMandatory() {
            return isMandatory;
        }

        public void setIsMandatory(boolean isMandatory) {
            this.isMandatory = isMandatory;
        }
    }

    public static class TimelineDataBean {
        /**
         * submittedByLastname : Wamburu
         * submittedByFirstname : Peter
         * submittedByUsername : DISABLED_16_DELETED_Peter
         * submittedOnDate : [2019,6,26]
         */

        private String submittedByLastname;
        private String submittedByFirstname;
        private String submittedByUsername;
        private List<Integer> submittedOnDate;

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

        public List<Integer> getSubmittedOnDate() {
            return submittedOnDate;
        }

        public void setSubmittedOnDate(List<Integer> submittedOnDate) {
            this.submittedOnDate = submittedOnDate;
        }
    }
}
