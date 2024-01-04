package com.lipalater.loan.dto.system.codevalue;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = {"id"})
public class CodeValueAddCommand extends CodeValueSaveCommand {

}
