package com.lipalater.loan.domain.calendar.domain;

import com.lipalater.loan.domain.common.model.BaseModel;
import java.time.LocalDate;

public class CalendarHistory extends BaseModel {

  private Calendar calendar;

  private String title;

  private String description;

  private String location;

  private LocalDate startDate;

  private LocalDate endDate;

  private Integer duration;

  private Integer typeId;

  private boolean repeating = false;

  private String recurrence;

  private Integer remindById;

  private Integer firstReminder;

  private Integer secondReminder;

  protected CalendarHistory() {

  }

  public CalendarHistory(Calendar calendar, LocalDate startDate) {
    this.calendar = calendar;
    this.title = calendar.getTitle();
    this.description = calendar.getDescription();
    this.location = calendar.getLocation();
    this.startDate = startDate;
    this.endDate = calendar.getStartDate();// Calendar start date become end
    // date for history data.
    this.duration = calendar.getDuration();
    this.typeId = calendar.getTypeId();
    this.repeating = calendar.isRepeating();
    this.recurrence = calendar.getRecurrence();
    this.remindById = calendar.getRemindById();
    this.firstReminder = calendar.getFirstReminder();
    this.secondReminder = calendar.getSecondReminder();
  }

  public String getRecurrence() {
    return this.recurrence;
  }

  public LocalDate getStartDateLocalDate() {
    return this.startDate;
  }

  public LocalDate getEndDateLocalDate() {
    return this.endDate;
  }

  public boolean isEndDateAfterOrEqual(final LocalDate compareDate) {
    if (this.endDate != null && compareDate != null) {
      if (getEndDateLocalDate().isAfter(compareDate) || getEndDateLocalDate().isEqual(
          compareDate)) {
        return true;
      }
    }
    return false;
  }

  public boolean isStartDateBeforeOrEqual(final LocalDate compareDate) {
    if (this.startDate != null && compareDate != null) {
      if (getStartDateLocalDate().isBefore(compareDate) || getStartDateLocalDate().equals(
          compareDate)) {
        return true;
      }
    }
    return false;
  }

  public boolean isBetweenStartAndEndDate(final LocalDate compareDate) {
    if (isStartDateBeforeOrEqual(compareDate)) {
      if (getEndDateLocalDate() == null || isEndDateAfterOrEqual(compareDate)) {
        return true;
      }
    }
    return false;
  }

  public void updateEndDate(LocalDate historyCalEndDate) {
    this.endDate = historyCalEndDate;
  }

  public Calendar getCalendar() {
    return this.calendar;
  }

}
