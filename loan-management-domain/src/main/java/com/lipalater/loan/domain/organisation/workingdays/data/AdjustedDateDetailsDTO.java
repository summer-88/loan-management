package com.lipalater.loan.domain.organisation.workingdays.data;

import java.time.LocalDate;

public class AdjustedDateDetailsDTO {

  /**
   * Variable tracks the current schedule date that has been changed
   */
  LocalDate changedScheduleDate;
  /**
   * Variable tracks If the meeting has been changed , i.e future schedule also changes along with
   * the current repayments date.
   */
  LocalDate changedActualRepaymentDate;

  /**
   * Variable tracks the next repayment period due date
   */
  LocalDate nextRepaymentPeriodDueDate;

  public AdjustedDateDetailsDTO(final LocalDate changedScheduleDate,
      final LocalDate changedActualRepaymentDate) {
    this.changedScheduleDate = changedScheduleDate;
    this.changedActualRepaymentDate = changedActualRepaymentDate;
  }

  public AdjustedDateDetailsDTO(final LocalDate changedScheduleDate,
      final LocalDate changedActualRepaymentDate,
      final LocalDate nextRepaymentPeriodDueDate) {
    this.changedScheduleDate = changedScheduleDate;
    this.changedActualRepaymentDate = changedActualRepaymentDate;
    this.nextRepaymentPeriodDueDate = nextRepaymentPeriodDueDate;
  }

  public LocalDate getChangedScheduleDate() {
    return this.changedScheduleDate;
  }

  public void setChangedScheduleDate(final LocalDate changedScheduleDate) {
    this.changedScheduleDate = changedScheduleDate;
  }

  public LocalDate getChangedActualRepaymentDate() {
    return this.changedActualRepaymentDate;
  }

  public void setChangedActualRepaymentDate(final LocalDate changedActualRepaymentDate) {
    this.changedActualRepaymentDate = changedActualRepaymentDate;
  }

  public LocalDate getNextRepaymentPeriodDueDate() {
    return this.nextRepaymentPeriodDueDate;
  }

  public void setNextRepaymentPeriodDueDate(final LocalDate nextRepaymentPeriodDueDate) {
    this.nextRepaymentPeriodDueDate = nextRepaymentPeriodDueDate;
  }
}
