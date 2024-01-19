package com.lipalater.loan.dto.tax.data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TaxComponentHistoryData implements Serializable {

  @Serial
  private static final long serialVersionUID = -9000878222460545047L;

  private final BigDecimal percentage;

  private final LocalDate startDate;

  private final LocalDate endDate;

}
