package com.lipalater.loan.domain.organisation.workingdays.domain;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;


public class WorkingDays extends BaseModel implements Entity<WorkingDays, Long> {

  @Serial
  private static final long serialVersionUID = -3945705930518724090L;

  private String recurrence;

  private Integer repaymentReschedulingType;

  private Boolean extendTermForDailyRepayments;

  private Boolean extendTermForRepaymentsOnHolidays;

  public WorkingDays() {

  }

  protected WorkingDays(final String recurrence, final Integer repaymentReschedulingType,
      final Boolean extendTermForDailyRepayments,
      final Boolean extendTermForRepaymentsOnHolidays) {
    this.recurrence = recurrence;
    this.repaymentReschedulingType = repaymentReschedulingType;
    this.extendTermForDailyRepayments = extendTermForDailyRepayments;
    this.extendTermForRepaymentsOnHolidays = extendTermForRepaymentsOnHolidays;
  }

  /**
   * @return the recurrence
   */
  public String getRecurrence() {
    return this.recurrence;
  }

  /**
   * @return the repaymentReschedulingType
   */
  public Integer getRepaymentReschedulingType() {
    return this.repaymentReschedulingType;
  }

  public void setRepaymentReschedulingType(Integer repaymentReschedulingType) {
    this.repaymentReschedulingType = repaymentReschedulingType;
  }

  public Boolean getExtendTermForDailyRepayments() {
    return this.extendTermForDailyRepayments;
  }

  public Boolean getExtendTermForRepaymentsOnHolidays() {
    return this.extendTermForRepaymentsOnHolidays;
  }

  @Override
  public Long id() {
    return getId();
  }
}
