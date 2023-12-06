package com.lipalater.loan.dto.organization.user;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = {"id"})
public class UserAddCmd extends UserSaveCmd {

}
