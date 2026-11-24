package com.lipalater.loan.dto.product.loan;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class LoanProductListQry extends PageQuery {

  private String productName;

  private Integer productGroupId;

  private String interestType;

  private String amortizationMethod;

  private String repaymentFrequencyType;

  private String interestRateFrequencyType;
}
