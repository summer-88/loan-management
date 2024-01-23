package com.lipalater.loan.dto.loan.account;

import com.lipalater.loan.dto.loan.enums.LoanStatus;
import com.lipalater.loan.dto.loan.enums.LoanSubStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "LoanInfoDto")
public class LoanInfoDto implements Serializable {

  @Serial
  private static final long serialVersionUID = -6736457417113215736L;

  private Long id;

  private Long productId;

  private String name;

  private LoanStatus loanStatus;

  private LoanSubStatus loanSubStatus;

  private String customerName;

  private String customerId;

  private String originalOfficer;

  private String loanOfficer;

  private Boolean isNpa;

  private String currencyCode;
}
