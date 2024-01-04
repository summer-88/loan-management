package com.lipalater.loan.domain.organisation.holiday.service;

import com.lipalater.loan.domain.organisation.holiday.domain.Holiday;
import com.lipalater.loan.domain.organisation.workingdays.data.AdjustedDateDetailsDTO;
import java.time.LocalDate;
import java.util.List;


public final class HolidayUtil {

  private HolidayUtil() {

  }

  public static LocalDate getRepaymentRescheduleDateToIfHoliday(LocalDate repaymentDate,
      final List<Holiday> holidays) {

    for (final Holiday holiday : holidays) {
      if (repaymentDate.equals(holiday.getFromDateLocalDate()) || repaymentDate.equals(
          holiday.getToDateLocalDate())
          || (repaymentDate.isAfter(holiday.getFromDateLocalDate()) && repaymentDate.isBefore(
          holiday.getToDateLocalDate()))) {
        repaymentDate = getRepaymentRescheduleDateIfHoliday(repaymentDate, holidays);
      }
    }
    return repaymentDate;
  }

  private static LocalDate getRepaymentRescheduleDateIfHoliday(final LocalDate repaymentDate,
      final List<Holiday> holidays) {

    for (final Holiday holiday : holidays) {
      if (repaymentDate.equals(holiday.getFromDateLocalDate()) || repaymentDate.equals(
          holiday.getToDateLocalDate())
          || (repaymentDate.isAfter(holiday.getFromDateLocalDate()) && repaymentDate.isBefore(
          holiday.getToDateLocalDate()))) {
        // should be take from holiday
        return holiday.getRepaymentsRescheduledToLocalDate();
      }
    }
    return repaymentDate;
  }

  public static boolean isHoliday(final LocalDate date, final List<Holiday> holidays) {
    for (final Holiday holiday : holidays) {
      if (date.isEqual(holiday.getFromDateLocalDate()) || date.isEqual(holiday.getToDateLocalDate())
          || (date.isAfter(holiday.getFromDateLocalDate()) && date.isBefore(
          holiday.getToDateLocalDate()))) {
        return true;
      }
    }

    return false;
  }

  public static Holiday getApplicableHoliday(final LocalDate repaymentDate,
      final List<Holiday> holidays) {
    Holiday referredHoliday = null;
    for (final Holiday holiday : holidays) {
      if (!repaymentDate.isBefore(holiday.getFromDateLocalDate()) && !repaymentDate.isAfter(
          holiday.getToDateLocalDate())) {
        referredHoliday = holiday;
      }
    }
    return referredHoliday;
  }

  public static void updateRepaymentRescheduleDateToWorkingDayIfItIsHoliday(
      final AdjustedDateDetailsDTO adjustedDateDetailsDTO,
      final Holiday holiday) {
    if (holiday.getReScheduleType().isRescheduleToSpecificDate()) {
      adjustedDateDetailsDTO.setChangedScheduleDate(holiday.getRepaymentsRescheduledToLocalDate());
    }
  }
}
