package com.lipalater.loan.dto.organization.office;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = {"id"})
public class OfficeAddCmd extends OfficeSaveCmd {

}
