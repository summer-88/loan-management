package com.lipalater.loan.domain.calendar.domain;

import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_calendar_history")
public class CalendarHistory extends BaseEntity<CalendarHistory> {

  @Serial
  private static final long serialVersionUID = 8103778385825721126L;

  @ManyToOne(optional = false)
  @JoinColumn(name = "calendar_id", referencedColumnName = "id", nullable = false)
  private Calendar calendar;

  @Column(name = "title", length = 50, nullable = false)
  private String title;

  @Column(name = "description", length = 100, nullable = true)
  private String description;

  @Column(name = "location", length = 100, nullable = true)
  private String location;

  @Column(name = "start_date", nullable = false)
  private LocalDate startDate;

  @Column(name = "end_date", nullable = true)
  private LocalDate endDate;

  @Column(name = "duration", nullable = true)
  private Integer duration;

  @Column(name = "calendar_type_enum", nullable = false)
  private Integer typeId;

  @Column(name = "repeating", nullable = false)
  private boolean repeating = false;

  @Column(name = "recurrence", length = 100, nullable = true)
  private String recurrence;

  @Column(name = "remind_by_enum", nullable = true)
  private Integer remindById;

  @Column(name = "first_reminder", nullable = true)
  private Integer firstReminder;

  @Column(name = "second_reminder", nullable = true)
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

}
