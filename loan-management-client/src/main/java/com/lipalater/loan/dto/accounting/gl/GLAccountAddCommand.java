package com.lipalater.loan.dto.accounting.gl;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = {"id"})
public class GLAccountAddCommand extends GLAccountSaveCommand {

}
