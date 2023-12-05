package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.dto.loan.product.enums.ChargeCalculationType;
import com.lipalater.loan.dto.loan.product.enums.ChargeTimeType;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Data;

@Data
public class LoanCharge extends AuditableModel implements Entity<LoanCharge, Long>, Serializable {

  @Serial
  private static final long serialVersionUID = -7891428079602491392L;

  private Long id;

  private Long loanId;

  private Long chargeId;

  private BigDecimal amount;

  private ChargeTimeType chargeTimeType;

  private ChargeCalculationType chargeCalculationType;

  private LocalDate dueDate;

  @Override
  public Long id() {
    return null;
  }
}
