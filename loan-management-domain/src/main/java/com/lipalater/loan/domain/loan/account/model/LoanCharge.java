package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.loan.product.enums.ChargeCalculationType;
import com.lipalater.loan.dto.loan.product.enums.ChargeTimeType;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class LoanCharge extends AuditableModel implements Entity<LoanCharge, Long> {

  @Serial
  private static final long serialVersionUID = -7891428079602491392L;

  private Long loanId;

  private Long chargeId;

  private BigDecimal amount;

  private ChargeTimeType chargeTimeType;

  private ChargeCalculationType chargeCalculationType;

  private LocalDate dueDate;

  @Override
  public Long id() {
    return getId();
  }
}
