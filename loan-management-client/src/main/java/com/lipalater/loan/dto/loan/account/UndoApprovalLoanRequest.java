package com.lipalater.loan.dto.loan.account;

import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UndoApprovalLoanRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 915236121186440943L;

  private String notes;
}
