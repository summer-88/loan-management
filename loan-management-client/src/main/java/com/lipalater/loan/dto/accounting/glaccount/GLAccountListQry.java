package com.lipalater.loan.dto.accounting.glaccount;

import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.GLAccountUsage;
import com.lipalater.loan.dto.shared.PageQuery;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GLAccountListQry extends PageQuery {

  private GLAccountType type;

  private GLAccountUsage usage;

  private Boolean manualEntriesAllowed;

  private Boolean disabled;
}
