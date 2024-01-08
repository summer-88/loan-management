package com.lipalater.loan.dto.loan.account;

import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UndoWithdrawnByApplicantLoanRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 22369543762813092L;

  private String note;
}
