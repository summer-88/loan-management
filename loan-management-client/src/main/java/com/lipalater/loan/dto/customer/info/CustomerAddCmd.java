package com.lipalater.loan.dto.customer.info;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = {"id"})
public class CustomerAddCmd extends CustomerSaveCmd {

}
