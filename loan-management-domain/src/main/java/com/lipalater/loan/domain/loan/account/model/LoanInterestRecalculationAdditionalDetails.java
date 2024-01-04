package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;


@Getter
public class LoanInterestRecalculationAdditionalDetails extends AuditableModel {

  @Serial
  private static final long serialVersionUID = 2073818821308181446L;

  @Setter
  private LoanRepaymentScheduleInstallment loanRepaymentScheduleInstallment;

  private LocalDate effectiveDate;

  private BigDecimal amount;

  protected LoanInterestRecalculationAdditionalDetails() {

  }

  public LoanInterestRecalculationAdditionalDetails(final LocalDate effectiveDate,
      final BigDecimal amount) {
    if (effectiveDate != null) {
      this.effectiveDate = effectiveDate;
    }
    this.amount = amount;
  }

}
