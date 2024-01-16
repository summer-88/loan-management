package com.lipalater.loan.dto.loan.account;

import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UndoDisbursalLoanRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 494462653307953892L;

  private String notes;
}
