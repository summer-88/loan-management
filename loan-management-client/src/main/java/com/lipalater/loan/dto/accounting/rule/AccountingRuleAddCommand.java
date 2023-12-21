package com.lipalater.loan.dto.accounting.rule;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = {"id"})
public class AccountingRuleAddCommand extends AccountingRuleSaveCommand {

}
