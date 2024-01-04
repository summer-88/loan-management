package com.lipalater.loan.domain.calendar.domain;

import com.lipalater.loan.domain.common.model.BaseModel;

public class CalendarInstance extends BaseModel {

  private Calendar calendar;

  private Long entityId;

  private Integer entityTypeId;

  public CalendarInstance(final Calendar calendar, final Long entityId,
      final Integer entityTypeId) {
    this.calendar = calendar;
    this.entityId = entityId;
    this.entityTypeId = entityTypeId;
  }

  protected CalendarInstance() {

  }

  public static CalendarInstance from(final Calendar calendar, final Long entityId,
      final Integer entityTypeId) {
    return new CalendarInstance(calendar, entityId, entityTypeId);
  }

  public void updateCalendar(final Calendar calendar) {
    this.calendar = calendar;
  }

  public Calendar getCalendar() {
    return this.calendar;
  }

  public Long getEntityId() {
    return this.entityId;
  }

  public Integer getEntityTypeId() {
    return this.entityTypeId;
  }

}
