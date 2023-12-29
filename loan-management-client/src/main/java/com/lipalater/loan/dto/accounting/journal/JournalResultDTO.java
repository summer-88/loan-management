package com.lipalater.loan.dto.accounting.journal;

import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class JournalResultDTO implements Serializable {

  @Serial
  private static final long serialVersionUID = -8594116279924305399L;

  private Long officeId;

  private String transactionId;
}
