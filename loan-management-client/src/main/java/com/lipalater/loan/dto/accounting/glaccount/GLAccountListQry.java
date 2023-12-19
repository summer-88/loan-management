package com.lipalater.loan.dto.accounting.glaccount;

import lombok.Data;

@Data
public class GLAccountListQry {

  private String type;

  private String usage;

  private Boolean manualEntriesAllowed;

  private Boolean disabled;
}
