package com.lipalater.loan.dto.accounting.glaccount;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GLAccountListQry extends PageQuery {

  private String type;

  private String usage;

  private Boolean manualEntriesAllowed;

  private Boolean disabled;
}
