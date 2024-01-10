package com.lipalater.loan.migration.dto;

import java.util.List;

public class StaffDTO {

    /**
     * id : 27
     * firstname : Derrick
     * lastname : Amutavi
     * displayName : Amutavi, Derrick
     * officeId : 1
     * officeName : Nairobi HQ
     * isLoanOfficer : true
     * isActive : true
     * joiningDate : [2018,12,13]
     * userId : 0
     * tellerId : 0
     */

    private int id;
    private String firstname;
    private String lastname;
    private String displayName;
    private int officeId;
    private String officeName;
    private boolean isLoanOfficer;
    private boolean isActive;
    private int userId;
    private int tellerId;
    private List<Integer> joiningDate;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public List<Integer> getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(List<Integer> joiningDate) {
        this.joiningDate = joiningDate;
    }
}
