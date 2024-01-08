package com.lipalater.loan.dto.loan.account;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApproveLoanRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 6418863173523094620L;

  private LocalDate approvedOnDate;

  private String notes;
}
