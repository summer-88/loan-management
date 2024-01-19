package com.lipalater.loan.dto.accounting.glaccount.data;

import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.GLAccountUsage;
import com.lipalater.loan.dto.system.codevalue.data.CodeValueData;
import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class GLAccountData implements Serializable {

  @Serial
  private static final long serialVersionUID = 8490851114410057932L;

  private final Long id;
  private final String name;
  private final Long parentId;
  private final String glCode;
  private final Boolean disabled;
  private final Boolean manualEntriesAllowed;
  private final GLAccountType type;
  private final GLAccountUsage usage;
  private final String description;
  private final String nameDecorated;
  private final CodeValueData tagId;
  private final Long organizationRunningBalance;
}
