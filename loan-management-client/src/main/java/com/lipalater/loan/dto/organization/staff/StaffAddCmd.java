package com.lipalater.loan.dto.organization.staff;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = {"id"})
public class StaffAddCmd extends StaffSaveCmd {

}
