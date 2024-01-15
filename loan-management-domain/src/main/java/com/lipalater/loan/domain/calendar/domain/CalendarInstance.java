package com.lipalater.loan.domain.calendar.domain;

import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_calendar_instance")
public class CalendarInstance extends BaseEntity<CalendarInstance> {

  @Serial
  private static final long serialVersionUID = -4111438243869458154L;

  @ManyToOne(cascade = CascadeType.PERSIST)
  @JoinColumn(name = "calendar_id", nullable = false)
  private Calendar calendar;

  @Column(name = "entity_id", nullable = false)
  private Long entityId;

  @Column(name = "entity_type_enum", nullable = false)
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

}
