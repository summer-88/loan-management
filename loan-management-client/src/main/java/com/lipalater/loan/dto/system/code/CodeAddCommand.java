package com.lipalater.loan.dto.system.code;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = {"id"})
public class CodeAddCommand extends CodeSaveCommand {

}
