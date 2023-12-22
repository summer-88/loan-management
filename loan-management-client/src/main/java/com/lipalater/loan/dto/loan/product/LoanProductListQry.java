package com.lipalater.loan.dto.loan.product;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Data;

@Data
public class LoanProductListQry extends PageQuery {

  private String productName;

  private Integer productGroupId;

  private String interestType;

  private String amortizationMethod;

  private String repaymentFrequencyType;

  private String interestRateFrequencyType;
}
