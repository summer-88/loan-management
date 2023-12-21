package com.lipalater.loan.dto.accounting.rule;

import com.lipalater.loan.dto.accounting.glaccount.SimpleGLAccountDTO;
import com.lipalater.loan.dto.shared.DTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AccountingRuleDTO extends DTO {

  private Long officeId;

  private String officeName;

  private String name;

  private SimpleGLAccountDTO debitAccountHead;

  private SimpleGLAccountDTO creditAccountHead;

  private String description;

  private Boolean systemDefined;

  private Boolean allowMultipleCredits;

  private Boolean allowMultipleDebits;
}
