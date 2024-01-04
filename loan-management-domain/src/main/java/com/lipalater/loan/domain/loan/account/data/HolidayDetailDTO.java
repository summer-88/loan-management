package com.lipalater.loan.domain.loan.account.data;

import com.lipalater.loan.domain.organisation.holiday.domain.Holiday;
import com.lipalater.loan.domain.organisation.workingdays.domain.WorkingDays;
import java.util.List;


public class HolidayDetailDTO {

  final boolean isHolidayEnabled;
  final List<Holiday> holidays;
  final WorkingDays workingDays;
  final boolean allowTransactionsOnHoliday;
  final boolean allowTransactionsOnNonWorkingDay;

  public HolidayDetailDTO(final boolean isHolidayEnabled, final List<Holiday> holidays,
      final WorkingDays workingDays) {
    this.isHolidayEnabled = isHolidayEnabled;
    this.holidays = holidays;
    this.workingDays = workingDays;
    this.allowTransactionsOnHoliday = false;
    this.allowTransactionsOnNonWorkingDay = false;
  }

  public HolidayDetailDTO(final boolean isHolidayEnabled, final List<Holiday> holidays,
      final WorkingDays workingDays,
      final boolean allowTransactionsOnHoliday, final boolean allowTransactionsOnNonWorkingDay) {
    this.isHolidayEnabled = isHolidayEnabled;
    this.holidays = holidays;
    this.workingDays = workingDays;
    this.allowTransactionsOnHoliday = allowTransactionsOnHoliday;
    this.allowTransactionsOnNonWorkingDay = allowTransactionsOnNonWorkingDay;
  }

  public boolean isHolidayEnabled() {
    return this.isHolidayEnabled;
  }

  public List<Holiday> getHolidays() {
    return this.holidays;
  }

  public WorkingDays getWorkingDays() {
    return this.workingDays;
  }

  public boolean isAllowTransactionsOnHoliday() {
    return this.allowTransactionsOnHoliday;
  }

  public boolean isAllowTransactionsOnNonWorkingDay() {
    return this.allowTransactionsOnNonWorkingDay;
  }
}
