package com.lipalater.loan.dto.accounting.glclosure;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = {"officeId", "closingDate"})
public class GLClosureUpdateCommand extends GLClosureSaveCommand {

}
