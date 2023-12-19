package com.lipalater.loan.dto.accounting.glaccount;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = {"id"})
public class GLAccountAddCommand extends GLAccountSaveCommand {

}
