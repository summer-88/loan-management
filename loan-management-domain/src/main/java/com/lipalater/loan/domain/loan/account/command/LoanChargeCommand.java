package com.lipalater.loan.domain.loan.account.command;

import com.lipalater.loan.domain.loan.account.model.LoanCharge;
import com.lipalater.loan.dto.loan.product.enums.ChargeCalculationType;
import com.lipalater.loan.dto.loan.product.enums.ChargeTimeType;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Java object representation of {@link LoanCharge} API JSON.
 */
public class LoanChargeCommand implements Comparable<LoanChargeCommand> {

  @SuppressWarnings("unused")
  private final Long id;
  private final Long chargeId;
  private final BigDecimal amount;
  @SuppressWarnings("unused")
  private final ChargeTimeType chargeTimeType;
  @SuppressWarnings("unused")
  private final ChargeCalculationType chargeCalculationType;
  @SuppressWarnings("unused")
  private final LocalDate dueDate;

  public LoanChargeCommand(final Long id, final Long chargeId, final BigDecimal amount,
      final ChargeTimeType chargeTimeType,
      final ChargeCalculationType chargeCalculationType, final LocalDate dueDate) {
    this.id = id;
    this.chargeId = chargeId;
    this.amount = amount;
    this.chargeTimeType = chargeTimeType;
    this.chargeCalculationType = chargeCalculationType;
    this.dueDate = dueDate;
  }

  @Override
  public int compareTo(final LoanChargeCommand o) {
    int comparison = this.chargeId.compareTo(o.chargeId);
    if (comparison == 0) {
      comparison = this.amount.compareTo(o.amount);
    }
    return comparison;
  }
}
