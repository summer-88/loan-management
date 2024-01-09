package com.lipalater.loan.migration.dto;

import com.alibaba.fastjson.annotation.JSONField;

public class ClientIdentifierTypeDTO {


    /**
     * id : 2
     * name : National ID
     * description :
     * validationPolicy : null
     * mandatory : true
     * default : false
     * deleted : false
     * new : false
     */

    private int id;
    private String name;
    private String description;
    private Object validationPolicy;
    private boolean mandatory;
    @JSONField(name = "default")
    private boolean defaultX;
    private boolean deleted;
    @JSONField(name = "new")
    private boolean newX;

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

    public Object getValidationPolicy() {
        return validationPolicy;
    }

    public void setValidationPolicy(Object validationPolicy) {
        this.validationPolicy = validationPolicy;
    }

    public boolean isMandatory() {
        return mandatory;
    }

    public void setMandatory(boolean mandatory) {
        this.mandatory = mandatory;
    }

    public boolean isDefaultX() {
        return defaultX;
    }

    public void setDefaultX(boolean defaultX) {
        this.defaultX = defaultX;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    public boolean isNewX() {
        return newX;
    }

    public void setNewX(boolean newX) {
        this.newX = newX;
    }
}
