package com.lipalater.loan.domain.calendar.domain;


import com.lipalater.loan.domain.calendar.exception.CalendarDateException;
import com.lipalater.loan.domain.calendar.service.CalendarUtils;
import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.domain.util.DateUtils;
import com.lipalater.loan.dto.loan.enums.NthDayType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serial;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoField;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_calendar")
public class Calendar extends AuditableEntity<Calendar> {

  @Serial
  private static final long serialVersionUID = -4853458469939292634L;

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

  @Column(name = "meeting_time", nullable = true)
  private LocalTime meetingTime;

  @OneToMany(mappedBy = "calendar", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<CalendarHistory> calendarHistory = new HashSet<>();

  public Calendar() {

  }

  public Calendar(final String title, final String description, final String location,
      final LocalDate startDate, final LocalDate endDate,
      final Integer duration, final Integer typeId, final boolean repeating,
      final String recurrence, final Integer remindById,
      final Integer firstReminder, final Integer secondReminder, final LocalTime meetingTime) {
    this.title = StringUtils.defaultIfEmpty(title, null);
    this.description = StringUtils.defaultIfEmpty(description, null);
    this.location = StringUtils.defaultIfEmpty(location, null);
    this.startDate = startDate;
    this.endDate = endDate;
    this.duration = duration;
    this.typeId = typeId;
    this.repeating = repeating;
    this.recurrence = StringUtils.defaultIfEmpty(recurrence, null);
    this.remindById = remindById;
    this.firstReminder = firstReminder;
    this.secondReminder = secondReminder;
    this.meetingTime = meetingTime;
  }

  public static Calendar createRepeatingCalendar(final String title, final LocalDate startDate,
      final Integer typeId,
      final CalendarFrequencyType frequencyType, final Integer interval, final Integer repeatsOnDay,
      final Integer repeatsOnNthDayOfMonth) {
    final String recurrence = constructRecurrence(frequencyType, interval, repeatsOnDay,
        repeatsOnNthDayOfMonth);
    return createRepeatingCalendar(title, startDate, typeId, recurrence);
  }

  public static Calendar createRepeatingCalendar(final String title, final LocalDate startDate,
      final Integer typeId,
      final String recurrence) {
    final String description = null;
    final String location = null;
    final LocalDate endDate = null;
    final Integer duration = null;
    final boolean repeating = true;
    final Integer remindById = null;
    final Integer firstReminder = null;
    final Integer secondReminder = null;
    final LocalTime meetingtime = null;
    return new Calendar(title, description, location, startDate, endDate, duration, typeId,
        repeating, recurrence, remindById,
        firstReminder, secondReminder, meetingtime);
  }

  private static String constructRecurrence(final CalendarFrequencyType frequencyType,
      final Integer interval, final Integer repeatsOnDay,
      final Integer repeatsOnNthDayOfMonth) {
    final StringBuilder recurrenceBuilder = new StringBuilder(200);

    recurrenceBuilder.append("FREQ=");
    recurrenceBuilder.append(frequencyType.toString().toUpperCase());
    if (interval > 1) {
      recurrenceBuilder.append(";INTERVAL=");
      recurrenceBuilder.append(interval);
    }
    if (frequencyType.isWeekly()) {
      if (repeatsOnDay != null) {
        final CalendarWeekDaysType weekDays = CalendarWeekDaysType.fromInt(repeatsOnDay);
        if (!weekDays.isInvalid()) {
          recurrenceBuilder.append(";BYDAY=");
          recurrenceBuilder.append(weekDays.toString().toUpperCase());
        }
      }
    }
    if (frequencyType.isMonthly()) {
      if (repeatsOnNthDayOfMonth != null && (repeatsOnDay == null || repeatsOnDay.equals(
          CalendarWeekDaysType.INVALID.getValue()))) {
        if (repeatsOnNthDayOfMonth >= -1 && repeatsOnNthDayOfMonth <= 28) {
          recurrenceBuilder.append(";BYMONTHDAY=");
          recurrenceBuilder.append(repeatsOnNthDayOfMonth);
        }
      } else if (repeatsOnNthDayOfMonth != null && repeatsOnDay != null
          && !repeatsOnDay.equals(CalendarWeekDaysType.INVALID.getValue())) {
        final NthDayType nthDay = NthDayType.fromInt(repeatsOnNthDayOfMonth);
        if (!nthDay.isInvalid()) {
          recurrenceBuilder.append(";BYSETPOS=");
          recurrenceBuilder.append(nthDay.getValue());
        }
        final CalendarWeekDaysType weekday = CalendarWeekDaysType.fromInt(repeatsOnDay);
        if (!weekday.isInvalid()) {
          recurrenceBuilder.append(";BYDAY=");
          recurrenceBuilder.append(weekday.toString().toUpperCase());
        }
      }
    }
    return recurrenceBuilder.toString();
  }

  public Map<String, Object> updateStartDateAndDerivedFeilds(final LocalDate newMeetingStartDate) {

    final Map<String, Object> actualChanges = new LinkedHashMap<>(9);

    final LocalDate currentDate = DateUtils.getLocalDateOfTenant();

    if (newMeetingStartDate.isBefore(currentDate)) {
      final String defaultUserMessage = "New meeting effective from date cannot be in past";
      throw new CalendarDateException("new.start.date.cannot.be.in.past", defaultUserMessage,
          newMeetingStartDate,
          getStartDateLocalDate());
    } else if (isStartDateAfter(newMeetingStartDate) && isStartDateBeforeOrEqual(currentDate)) {
      // new meeting date should be on or after start date or current
      // date
      final String defaultUserMessage = "New meeting effective from date cannot be a date before existing meeting start date";
      throw new CalendarDateException("new.start.date.before.existing.date", defaultUserMessage,
          newMeetingStartDate,
          getStartDateLocalDate());
    } else {

      actualChanges.put("startDate", newMeetingStartDate.toString());
      this.startDate = newMeetingStartDate;

      /*
       * If meeting start date is changed then there is possibilities of recurring day may change, so derive the
       * recurring day and update it if it is changed. For weekly type is weekday and for monthly type it is day
       * of the month
       */

      CalendarFrequencyType calendarFrequencyType = CalendarUtils.getFrequency(this.recurrence);
      Integer interval = CalendarUtils.getInterval(this.recurrence);
      Integer repeatsOnDay = null;

      /*
       * Repeats on day, need to derive based on the start date
       */

      if (calendarFrequencyType.isWeekly()) {
        repeatsOnDay = newMeetingStartDate.get(ChronoField.DAY_OF_WEEK);
      } else if (calendarFrequencyType.isMonthly()) {
        repeatsOnDay = newMeetingStartDate.getDayOfMonth();
      }

      // TODO cover other recurrence also

      this.recurrence = constructRecurrence(calendarFrequencyType, interval, repeatsOnDay, null);

    }

    return actualChanges;

  }

  @SuppressWarnings("null")
  public Map<String, Object> updateRepeatingCalendar(final LocalDate calendarStartDate,
      final CalendarFrequencyType frequencyType,
      final Integer interval, final Integer repeatsOnDay, final Integer repeatsOnNthDay) {
    final Map<String, Object> actualChanges = new LinkedHashMap<>(9);

    if (calendarStartDate != null && this.startDate != null) {
      if (!calendarStartDate.equals(this.getStartDateLocalDate())) {
        actualChanges.put("startDate", calendarStartDate);
        this.startDate = calendarStartDate;
      }
    }

    final String newRecurrence = Calendar.constructRecurrence(frequencyType, interval, repeatsOnDay,
        repeatsOnNthDay);
    if (!StringUtils.isBlank(this.recurrence) && !newRecurrence.equalsIgnoreCase(this.recurrence)) {
      actualChanges.put("recurrence", newRecurrence);
      this.recurrence = newRecurrence;
    }
    return actualChanges;
  }

  public void setRecurrence(String recurrence) {
    this.recurrence = recurrence;
  }

  public LocalDate getStartDateLocalDate() {
    return this.startDate;
  }

  public LocalDate getEndDateLocalDate() {
    return this.endDate;
  }

  public Set<CalendarHistory> history() {
    return this.calendarHistory;
  }

  public boolean isStartDateBefore(final LocalDate compareDate) {
    if (this.startDate != null && compareDate != null && getStartDateLocalDate().isBefore(
        compareDate)) {
      return true;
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

  public boolean isStartDateAfter(final LocalDate compareDate) {
    if (this.startDate != null && compareDate != null && getStartDateLocalDate().isAfter(
        compareDate)) {
      return true;
    }
    return false;
  }

  public boolean isStartDateAfterOrEqual(final LocalDate compareDate) {
    if (this.startDate != null && compareDate != null) {
      if (getStartDateLocalDate().isAfter(compareDate) || getStartDateLocalDate().isEqual(
          compareDate)) {
        return true;
      }
    }
    return false;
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

  public boolean isBetweenStartAndEndDate(final LocalDate compareDate) {
    if (isStartDateBeforeOrEqual(compareDate)) {
      if (getEndDateLocalDate() == null || isEndDateAfterOrEqual(compareDate)) {
        return true;
      }
    }
    return false;
  }

  public boolean isValidRecurringDate(final LocalDate compareDate,
      Boolean isSkipRepaymentOnFirstMonth, Integer numberOfDays) {

    if (isBetweenStartAndEndDate(compareDate)) {
      return CalendarUtils.isValidRedurringDate(getRecurrence(), getStartDateLocalDate(),
          compareDate, isSkipRepaymentOnFirstMonth,
          numberOfDays);
    }

    // validate with history details.
    for (CalendarHistory history : history()) {
      if (history.isBetweenStartAndEndDate(compareDate)) {
        return CalendarUtils.isValidRedurringDate(history.getRecurrence(),
            history.getStartDateLocalDate(), compareDate,
            isSkipRepaymentOnFirstMonth, numberOfDays);
      }
    }

    return false;
  }

  public void updateStartAndEndDate(final LocalDate startDate, final LocalDate endDate) {

    final CalendarFrequencyType frequencyType = CalendarUtils.getFrequency(this.recurrence);
    final Integer interval = Integer.valueOf(CalendarUtils.getInterval(this.recurrence));
    final String newRecurrence = Calendar.constructRecurrence(frequencyType, interval,
        startDate.get(ChronoField.DAY_OF_WEEK), null);

    this.recurrence = newRecurrence;
    this.startDate = startDate;
    this.endDate = endDate;
  }

  public void updateCalendarHistory(final Set<CalendarHistory> calendarHistory) {
    this.calendarHistory = calendarHistory;
  }
}
