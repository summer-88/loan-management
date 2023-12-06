package com.lipalater.loan.dto.loan.group;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = {"id"})
public class ProductGroupAddCmd extends ProductGroupSaveCmd {

}
