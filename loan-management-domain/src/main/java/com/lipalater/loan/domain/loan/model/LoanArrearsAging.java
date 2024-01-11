package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.shared.Entity;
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
public class LoanArrearsAging extends BaseModel implements Entity<LoanArrearsAging, Long> {

  @Serial
  private static final long serialVersionUID = -890498596667661554L;

  private BigDecimal principalOverdueDerived;

  private BigDecimal interestOverdueDerived;

  private BigDecimal feeChargesOverdueDerived;

  private BigDecimal penaltyChargesOverdueDerived;

  private BigDecimal totalOverdueDerived;

  private LocalDate overdueSinceDateDerived;

  @Override
  public Long id() {
    return getId();
  }
}
