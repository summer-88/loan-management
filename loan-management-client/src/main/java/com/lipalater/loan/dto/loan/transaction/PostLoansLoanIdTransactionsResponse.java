package com.lipalater.loan.dto.loan.transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PostLoansLoanIdTransactionsResponse implements Serializable {

  @Serial
  private static final long serialVersionUID = -3495419527545455582L;
  @Schema(example = "1")
  private Long officeId;
  @Schema(example = "1")
  private Long clientId;
  @Schema(example = "1")
  private Long loanId;
  @Schema(example = "22")
  private Long resourceId;
}
