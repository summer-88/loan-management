package com.lipalater.loan.domain.calendar.domain;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
public class CalendarInstance extends BaseModel implements Entity<CalendarInstance, Long> {

  @Serial
  private static final long serialVersionUID = -4111438243869458154L;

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

  @Override
  public Long id() {
    return getId();
  }
}
