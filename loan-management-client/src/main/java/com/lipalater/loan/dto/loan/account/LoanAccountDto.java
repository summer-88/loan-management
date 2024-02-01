package com.lipalater.loan.dto.loan.account;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "LoanAccountHistoryDto")
public class LoanAccountDto implements Serializable {

  @Serial
  private static final long serialVersionUID = -1586202847541136584L;

  private String accountNo;

  private String productName;

  private BigDecimal outstanding;

  private LocalDate disburseDate;

  private String status; // Loans or Savings, so don't use enum
}