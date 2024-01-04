package com.lipalater.loan.domain.loan.account.data;

import com.lipalater.loan.domain.calendar.data.CalendarHistoryDataWrapper;
import com.lipalater.loan.domain.calendar.domain.Calendar;
import com.lipalater.loan.domain.calendar.domain.CalendarInstance;
import com.lipalater.loan.domain.loan.account.model.LoanScheduleGeneratorFactory;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.dto.loan.product.FloatingRateDTO;
import java.time.LocalDate;


public class ScheduleGeneratorDTO {

  final LoanScheduleGeneratorFactory loanScheduleFactory;
  final Currency applicationCurrency;
  final LocalDate calculatedRepaymentsStartingFromDate;
  final HolidayDetailDTO holidayDetailDTO;
  final CalendarInstance calendarInstanceForInterestRecalculation;
  final CalendarInstance compoundingCalendarInstance;
  final Long overdurPenaltyWaitPeriod;
  final FloatingRateDTO floatingRateDTO;
  final Calendar calendar;
  final CalendarHistoryDataWrapper calendarHistoryDataWrapper;
  final Boolean isInterestChargedFromDateAsDisbursementDateEnabled;
  final Integer numberOfdays;
  final boolean isSkipRepaymentOnFirstDayofMonth;
  final Boolean isChangeEmiIfRepaymentDateSameAsDisbursementDateEnabled;
  final boolean isFirstRepaymentDateAllowedOnHoliday;
  final boolean isInterestToBeRecoveredFirstWhenGreaterThanEMI;
  final boolean isPrincipalCompoundingDisabledForOverdueLoans;
  LocalDate recalculateFrom;

  public ScheduleGeneratorDTO(final LoanScheduleGeneratorFactory loanScheduleFactory,
      final Currency applicationCurrency,
      final LocalDate calculatedRepaymentsStartingFromDate, final HolidayDetailDTO holidayDetailDTO,
      final CalendarInstance calendarInstanceForInterestRecalculation,
      final CalendarInstance compoundingCalendarInstance,
      final LocalDate recalculateFrom, final Long overdurPenaltyWaitPeriod,
      final FloatingRateDTO floatingRateDTO,
      final Calendar calendar, final CalendarHistoryDataWrapper calendarHistoryDataWrapper,
      final Boolean isInterestChargedFromDateAsDisbursementDateEnabled, final Integer numberOfdays,
      final boolean isSkipRepaymentOnFirstDayofMonth,
      final Boolean isChangeEmiIfRepaymentDateSameAsDisbursementDateEnabled,
      final boolean isFirstRepaymentDateAllowedOnHoliday,
      final boolean isInterestToBeRecoveredFirstWhenGreaterThanEMI,
      final boolean isPrincipalCompoundingDisabledForOverdueLoans) {

    this.loanScheduleFactory = loanScheduleFactory;
    this.applicationCurrency = applicationCurrency;
    this.calculatedRepaymentsStartingFromDate = calculatedRepaymentsStartingFromDate;
    this.calendarInstanceForInterestRecalculation = calendarInstanceForInterestRecalculation;
    this.compoundingCalendarInstance = compoundingCalendarInstance;
    this.recalculateFrom = recalculateFrom;
    this.overdurPenaltyWaitPeriod = overdurPenaltyWaitPeriod;
    this.holidayDetailDTO = holidayDetailDTO;
    this.floatingRateDTO = floatingRateDTO;
    this.calendar = calendar;
    this.calendarHistoryDataWrapper = calendarHistoryDataWrapper;
    this.isInterestChargedFromDateAsDisbursementDateEnabled = isInterestChargedFromDateAsDisbursementDateEnabled;
    this.numberOfdays = numberOfdays;
    this.isSkipRepaymentOnFirstDayofMonth = isSkipRepaymentOnFirstDayofMonth;
    this.isChangeEmiIfRepaymentDateSameAsDisbursementDateEnabled = isChangeEmiIfRepaymentDateSameAsDisbursementDateEnabled;
    this.isFirstRepaymentDateAllowedOnHoliday = isFirstRepaymentDateAllowedOnHoliday;
    this.isInterestToBeRecoveredFirstWhenGreaterThanEMI = isInterestToBeRecoveredFirstWhenGreaterThanEMI;
    this.isPrincipalCompoundingDisabledForOverdueLoans = isPrincipalCompoundingDisabledForOverdueLoans;
  }

  public LoanScheduleGeneratorFactory getLoanScheduleFactory() {
    return this.loanScheduleFactory;
  }

  public Currency getApplicationCurrency() {
    return this.applicationCurrency;
  }

  public LocalDate getCalculatedRepaymentsStartingFromDate() {
    return this.calculatedRepaymentsStartingFromDate;
  }

  public CalendarInstance getCalendarInstanceForInterestRecalculation() {
    return this.calendarInstanceForInterestRecalculation;
  }

  public LocalDate getRecalculateFrom() {
    return this.recalculateFrom;
  }

  public void setRecalculateFrom(LocalDate recalculateFrom) {
    this.recalculateFrom = recalculateFrom;
  }

  public Long getOverdurPenaltyWaitPeriod() {
    return this.overdurPenaltyWaitPeriod;
  }

  public int getPenaltyWaitPeriod() {
    int penaltyWaitPeriod = 0;
    if (this.overdurPenaltyWaitPeriod != null) {
      penaltyWaitPeriod = this.overdurPenaltyWaitPeriod.intValue();
    }
    return penaltyWaitPeriod;
  }

  public HolidayDetailDTO getHolidayDetailDTO() {
    return this.holidayDetailDTO;
  }

  public CalendarInstance getCompoundingCalendarInstance() {
    return this.compoundingCalendarInstance;
  }

  public FloatingRateDTO getFloatingRateDTO() {
    return this.floatingRateDTO;
  }

  public Calendar getCalendar() {
    return this.calendar;
  }

  public CalendarHistoryDataWrapper getCalendarHistoryDataWrapper() {
    return this.calendarHistoryDataWrapper;
  }

  public Boolean isInterestChargedFromDateAsDisbursementDateEnabled() {
    return this.isInterestChargedFromDateAsDisbursementDateEnabled;
  }

  public Integer getNumberOfdays() {
    return numberOfdays;
  }

  public boolean isSkipRepaymentOnFirstDayofMonth() {
    return isSkipRepaymentOnFirstDayofMonth;
  }

  public Boolean isChangeEmiIfRepaymentDateSameAsDisbursementDateEnabled() {
    return this.isChangeEmiIfRepaymentDateSameAsDisbursementDateEnabled;
  }

  public boolean isFirstRepaymentDateAllowedOnHoliday() {
    return isFirstRepaymentDateAllowedOnHoliday;
  }

  public boolean isInterestToBeRecoveredFirstWhenGreaterThanEMI() {
    return isInterestToBeRecoveredFirstWhenGreaterThanEMI;
  }

  public boolean isPrincipalCompoundingDisabledForOverdueLoans() {
    return isPrincipalCompoundingDisabledForOverdueLoans;
  }
}
