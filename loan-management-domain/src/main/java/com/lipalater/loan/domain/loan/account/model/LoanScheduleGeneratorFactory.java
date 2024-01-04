package com.lipalater.loan.domain.loan.account.model;


import com.lipalater.loan.dto.loan.product.enums.InterestType;

public interface LoanScheduleGeneratorFactory {

  LoanScheduleGenerator create(InterestType interestType);
}
