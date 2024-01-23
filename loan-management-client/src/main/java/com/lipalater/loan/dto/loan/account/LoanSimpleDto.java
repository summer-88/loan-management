package com.lipalater.loan.dto.loan.account;

import com.lipalater.loan.dto.loan.enums.LoanStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "LoanSimpleDto")
public class LoanSimpleDto implements Serializable {

  @Serial
  private static final long serialVersionUID = 3479100795833769573L;

  private Long id;

  private String accountNumber;

  private String branchName;

  private String officerName;

  private String customerName;

  private LocalDate disbursementDate;

  private String loanProductName;

  private BigDecimal totalPrincipalDisbursed;

  private BigDecimal totalOutstanding;

  private LoanStatus loanStatus;
}
