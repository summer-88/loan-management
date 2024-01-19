package com.lipalater.loan.dto.product.loan.data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoanProductGuaranteeData implements Serializable {

  @Serial
  private static final long serialVersionUID = 1591467329235853833L;

  private final Long id;

  private final Long productId;

  private final BigDecimal mandatoryGuarantee;

  private final BigDecimal minimumGuaranteeFromOwnFunds;

  private final BigDecimal minimumGuaranteeFromGuarantor;
}
