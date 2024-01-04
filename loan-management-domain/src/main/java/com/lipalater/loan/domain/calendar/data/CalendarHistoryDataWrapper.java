package com.lipalater.loan.domain.calendar.data;

import com.lipalater.loan.domain.calendar.domain.CalendarHistory;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import lombok.Getter;


@Getter
public class CalendarHistoryDataWrapper {

  private final List<CalendarHistory> calendarHistoryList;

  public CalendarHistoryDataWrapper(final Set<CalendarHistory> calendarHistoryList) {
    this.calendarHistoryList = new ArrayList<>();
    this.calendarHistoryList.addAll(calendarHistoryList);
    final Comparator<CalendarHistory> orderByDate = Comparator.comparing(
        CalendarHistory::getEndDateLocalDate);
    this.calendarHistoryList.sort(orderByDate);
  }

  public CalendarHistory getCalendarHistory(final LocalDate dueRepaymentPeriodDate) {
    CalendarHistory calendarHistory = null;
    for (CalendarHistory history : this.calendarHistoryList) {
      if (history.getEndDateLocalDate().isAfter(dueRepaymentPeriodDate)) {
        calendarHistory = history;
        break;
      }
    }
    return calendarHistory;
  }

}
