package com.lipalater.loan.dto.loan.rate.data;

import com.lipalater.loan.dto.product.loan.enums.RateAppliesTo;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RateData implements Serializable {

  @Serial
  private static final long serialVersionUID = 4114160027265830520L;

  private Long id;

  private String name;

  private BigDecimal percentage;

  private RateAppliesTo productApply;

  private boolean active;
}
