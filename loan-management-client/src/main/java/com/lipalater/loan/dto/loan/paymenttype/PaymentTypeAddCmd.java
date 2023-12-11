package com.lipalater.loan.dto.loan.paymenttype;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = {"id"})
public class PaymentTypeAddCmd extends PaymentTypeSaveCmd {

}
