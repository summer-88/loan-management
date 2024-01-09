package com.lipalater.loan.migration.dto;

import com.alibaba.fastjson.annotation.JSONField;

public class ClientIdentifierValidationDTO {

    /**
     * id : 1
     * regex : ^.{1,50}$
     * description :  1 character and not more that 50 characters long
     * code : Validation_Policy_CODE
     * new : false
     */

    private int id;
    private String regex;
    private String description;
    private String code;
    @JSONField(name = "new")
    private boolean newX;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRegex() {
        return regex;
    }

    public void setRegex(String regex) {
        this.regex = regex;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public boolean isNewX() {
        return newX;
    }

    public void setNewX(boolean newX) {
        this.newX = newX;
    }
}
