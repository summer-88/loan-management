package com.lipalater.loan.dto.loan.product;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Data;

@Data
public class LoanListQry extends PageQuery {

  private Long officeId;

  private String externalId;

  private Long groupId;

  private String accountNo;

  private String disbursementFromDate;

  private String disbursementToDate;

  private Long modifiedSinceTimestamp;

}
