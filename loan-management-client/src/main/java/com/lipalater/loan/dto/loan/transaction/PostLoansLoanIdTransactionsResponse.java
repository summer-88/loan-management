package com.lipalater.loan.dto.loan.transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostLoansLoanIdTransactionsResponse implements Serializable {

  @Serial
  private static final long serialVersionUID = -3495419527545455582L;
  @Schema(example = "1")
  private Integer officeId;
  @Schema(example = "1")
  private Integer clientId;
  @Schema(example = "1")
  private Integer loanId;
  @Schema(example = "22")
  private Integer resourceId;
}
