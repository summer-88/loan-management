package com.lipalater.loan.migration.dto;

public class RoleDTO {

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
