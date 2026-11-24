package com.lipalater.loan.dto.product.loan;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class LoanListQry extends PageQuery {

  private Long officeId;

  private String externalId;

  private Long groupId;

  private String accountNo;

  private String disbursementFromDate;

  private String disbursementToDate;

  private Long modifiedSinceTimestamp;

}
