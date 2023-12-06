package com.lipalater.loan.dto.organization.role;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = {"id"})
public class RoleAddCmd extends RoleSaveCmd {

}
