package com.lipalater.loan.dto.accounting.journal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = {"id"})
public class FinancialActivityAccountAddCommand extends FinancialActivityAccountSaveCommand {

}
