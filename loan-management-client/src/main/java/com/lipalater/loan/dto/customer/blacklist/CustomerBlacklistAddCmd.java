package com.lipalater.loan.dto.customer.blacklist;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = {"id"})
public class CustomerBlacklistAddCmd extends CustomerBlacklistSaveCmd {

}