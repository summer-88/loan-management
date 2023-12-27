package com.lipalater.loan.dto.accounting.journal;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JournalEntryListQry extends PageQuery {

  private Long officeId;

  private Long glAccountId;

  private String transactionId;

  private String fromDate;

  private String endDate;
}
