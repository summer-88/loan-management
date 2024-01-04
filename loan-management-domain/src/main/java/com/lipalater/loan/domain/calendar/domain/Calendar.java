package com.lipalater.loan.domain.calendar.domain;


import com.lipalater.loan.domain.calendar.exception.CalendarDateException;
import com.lipalater.loan.domain.calendar.service.CalendarUtils;
import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.util.DateUtils;
import com.lipalater.loan.dto.loan.enums.NthDayType;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoField;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.StringUtils;


public class Calendar extends AuditableModel {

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

  private LocalTime meetingtime;

  private Set<CalendarHistory> calendarHistory = new HashSet<>();

  protected Calendar() {

  }

  public Calendar(final String title, final String description, final String location,
      final LocalDate startDate, final LocalDate endDate,
      final Integer duration, final Integer typeId, final boolean repeating,
      final String recurrence, final Integer remindById,
      final Integer firstReminder, final Integer secondReminder, final LocalTime meetingtime) {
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
    this.meetingtime = meetingtime;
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

  public String getTitle() {
    return this.title;
  }

  public String getDescription() {
    return this.description;
  }

  public String getLocation() {
    return this.location;
  }

  public LocalDate getStartDate() {
    return this.startDate;
  }

  public LocalDate getEndDate() {
    return this.endDate;
  }

  public Integer getDuration() {
    return this.duration;
  }

  public Integer getTypeId() {
    return this.typeId;
  }

  public boolean isRepeating() {
    return this.repeating;
  }

  public String getRecurrence() {
    return this.recurrence;
  }

  public void setRecurrence(String recurrence) {
    this.recurrence = recurrence;
  }

  public Integer getRemindById() {
    return this.remindById;
  }

  public Integer getFirstReminder() {
    return this.firstReminder;
  }

  public Integer getSecondReminder() {
    return this.secondReminder;
  }

  public LocalTime getMeetingTime() {
    return this.meetingtime;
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

  public Set<CalendarHistory> getCalendarHistory() {
    return this.calendarHistory;
  }

  public void updateCalendarHistory(final Set<CalendarHistory> calendarHistory) {
    this.calendarHistory = calendarHistory;
  }
}
