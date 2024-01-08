package com.lipalater.loan.dto.loan.account;

import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UndoRejectLoanRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 6115983537552344119L;

  private String notes;
}
