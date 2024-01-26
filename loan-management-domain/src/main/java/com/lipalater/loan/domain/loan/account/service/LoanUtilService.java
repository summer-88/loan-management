package com.lipalater.loan.domain.loan.account.service;


import com.lipalater.loan.domain.calendar.data.CalendarHistoryDataWrapper;
import com.lipalater.loan.domain.calendar.domain.Calendar;
import com.lipalater.loan.domain.calendar.domain.CalendarEntityType;
import com.lipalater.loan.domain.calendar.domain.CalendarHistory;
import com.lipalater.loan.domain.calendar.domain.CalendarInstance;
import com.lipalater.loan.domain.calendar.repository.CalendarInstanceRepository;
import com.lipalater.loan.domain.calendar.service.CalendarUtils;
import com.lipalater.loan.domain.loan.account.data.HolidayDetailDTO;
import com.lipalater.loan.domain.loan.account.data.ScheduleGeneratorDTO;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.model.LoanScheduleGeneratorFactory;
import com.lipalater.loan.domain.loan.product.model.LoanProductRelatedDetail;
import com.lipalater.loan.domain.organisation.holiday.domain.Holiday;
import com.lipalater.loan.domain.organisation.holiday.domain.HolidayStatusType;
import com.lipalater.loan.domain.organisation.holiday.repository.HolidayRepository;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.domain.organisation.workingdays.domain.WorkingDays;
import com.lipalater.loan.domain.organisation.workingdays.repository.WorkingDaysRepository;
import com.lipalater.loan.domain.system.service.ConfigurationDomainService;
import com.lipalater.loan.dto.product.loan.FloatingRateDTO;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class LoanUtilService {

  private final CurrencyRepository currencyRepository;
  private final CalendarInstanceRepository calendarInstanceRepository;
  private final ConfigurationDomainService configurationDomainService;
  private final LoanScheduleGeneratorFactory loanScheduleFactory;
  private final HolidayRepository holidayRepository;
  private final WorkingDaysRepository workingDaysRepository;

  public ScheduleGeneratorDTO buildScheduleGeneratorDTO(final Loan loan,
      final LocalDate recalculateFrom) {
    final HolidayDetailDTO holidayDetailDTO = null;
    return buildScheduleGeneratorDTO(loan, recalculateFrom, holidayDetailDTO);
  }

  public ScheduleGeneratorDTO buildScheduleGeneratorDTO(final Loan loan,
      final LocalDate recalculateFrom,
      final HolidayDetailDTO holidayDetailDTO) {
    HolidayDetailDTO holidayDetails = holidayDetailDTO;
    if (holidayDetailDTO == null) {
      holidayDetails = constructHolidayDTO(loan);
    }
    Currency applicationCurrency = this.currencyRepository.findByCode(loan.getCurrencyCode())
        .orElse(null);
    final CalendarInstance calendarInstance = this.calendarInstanceRepository.findByEntityIdAndEntityTypeId(
        loan.getId(),
        CalendarEntityType.LOANS.getValue());
    Calendar calendar = null;
    CalendarHistoryDataWrapper calendarHistoryDataWrapper = null;
    if (calendarInstance != null) {
      calendar = calendarInstance.getCalendar();
      Set<CalendarHistory> calendarHistory = calendar.getCalendarHistory();
      calendarHistoryDataWrapper = new CalendarHistoryDataWrapper(calendarHistory);
    }
    LocalDate calculatedRepaymentsStartingFromDate = this.getCalculatedRepaymentsStartingFromDate(
        loan.getDisbursementDate(), loan,
        calendarInstance, calendarHistoryDataWrapper);
    CalendarInstance restCalendarInstance = null;
    CalendarInstance compoundingCalendarInstance = null;
    Long overdurPenaltyWaitPeriod = null;
    if (loan.repaymentScheduleDetail().isInterestRecalculationEnabled()) {
      restCalendarInstance = calendarInstanceRepository.findByEntityIdAndEntityTypeId(
          loan.loanInterestRecalculationDetailId(),
          CalendarEntityType.LOAN_RECALCULATION_REST_DETAIL.getValue());
      compoundingCalendarInstance = calendarInstanceRepository.findByEntityIdAndEntityTypeId(
          loan.loanInterestRecalculationDetailId(),
          CalendarEntityType.LOAN_RECALCULATION_COMPOUNDING_DETAIL.getValue());
      overdurPenaltyWaitPeriod = this.configurationDomainService.retrievePenaltyWaitPeriod();
    }
    final Boolean isInterestChargedFromDateAsDisbursementDateEnabled = this.configurationDomainService
        .isInterestChargedFromDateSameAsDisbursementDate();
    FloatingRateDTO floatingRateDTO = null;
    Boolean isSkipRepaymentOnFirstMonth = false;
    Integer numberOfDays = 0;
    final Boolean isChangeEmiIfRepaymentDateSameAsDisbursementDateEnabled = this.configurationDomainService
        .isChangeEmiIfRepaymentDateSameAsDisbursementDateEnabled();

    boolean isFirstRepaymentDateAllowedOnHoliday = this.configurationDomainService
        .isFirstRepaymentDateAfterRescheduleAllowedOnHoliday();

    boolean isInterestToBeRecoveredFirstWhenGreaterThanEMI = this.configurationDomainService
        .isInterestToBeRecoveredFirstWhenGreaterThanEMI();
    boolean isPrincipalCompoundingDisabledForOverdueLoans = this.configurationDomainService
        .isPrincipalCompoundingDisabledForOverdueLoans();

    return new ScheduleGeneratorDTO(loanScheduleFactory, applicationCurrency,
        calculatedRepaymentsStartingFromDate, holidayDetails, restCalendarInstance,
        compoundingCalendarInstance, recalculateFrom,
        overdurPenaltyWaitPeriod, floatingRateDTO, calendar, calendarHistoryDataWrapper,
        isInterestChargedFromDateAsDisbursementDateEnabled, numberOfDays,
        isSkipRepaymentOnFirstMonth,
        isChangeEmiIfRepaymentDateSameAsDisbursementDateEnabled,
        isFirstRepaymentDateAllowedOnHoliday,
        isInterestToBeRecoveredFirstWhenGreaterThanEMI,
        isPrincipalCompoundingDisabledForOverdueLoans);
  }

  private HolidayDetailDTO constructHolidayDTO(final Loan loan) {
    final boolean isHolidayEnabled = this.configurationDomainService.isRescheduleRepaymentsOnHolidaysEnabled();
    final List<Holiday> holidays = this.holidayRepository.findByOfficeIdAndGreaterThanDate(
        loan.getOfficeId(),
        loan.getDisbursementDate(), HolidayStatusType.ACTIVE.getValue());
    final WorkingDays workingDays = this.workingDaysRepository.findOne();
    final boolean allowTransactionsOnHoliday = this.configurationDomainService.allowTransactionsOnHolidayEnabled();
    final boolean allowTransactionsOnNonWorkingDay = this.configurationDomainService.allowTransactionsOnNonWorkingDayEnabled();

    return new HolidayDetailDTO(isHolidayEnabled, holidays, workingDays, allowTransactionsOnHoliday,
        allowTransactionsOnNonWorkingDay);
  }

  private LocalDate getCalculatedRepaymentsStartingFromDate(final LocalDate actualDisbursementDate,
      final Loan loan,
      final CalendarInstance calendarInstance,
      final CalendarHistoryDataWrapper calendarHistoryDataWrapper) {
    final Calendar calendar = calendarInstance == null ? null : calendarInstance.getCalendar();
    return calculateRepaymentStartingFromDate(actualDisbursementDate, loan, calendar,
        calendarHistoryDataWrapper);
  }

  private LocalDate calculateRepaymentStartingFromDate(final LocalDate actualDisbursementDate,
      final Loan loan, final Calendar calendar,
      final CalendarHistoryDataWrapper calendarHistoryDataWrapper) {
    LocalDate calculatedRepaymentsStartingFromDate = loan.getExpectedFirstRepaymentOnDate();
    if (calendar != null) { // sync repayments

      if (calculatedRepaymentsStartingFromDate == null && !calendar.getCalendarHistory().isEmpty()
          && calendarHistoryDataWrapper != null) {
        // generate the first repayment date based on calendar history
        calculatedRepaymentsStartingFromDate = generateCalculatedRepaymentStartDate(
            calendarHistoryDataWrapper,
            actualDisbursementDate, loan);
        return calculatedRepaymentsStartingFromDate;
      }

      // TODO: AA - user provided first repayment date takes precedence
      // over recalculated meeting date
      if (calculatedRepaymentsStartingFromDate == null) {
        // FIXME: AA - Possibility of having next meeting date
        // immediately after disbursement date,
        // need to have minimum number of days gap between disbursement
        // and first repayment date.
        final LoanProductRelatedDetail repaymentScheduleDetails = loan.repaymentScheduleDetail();
        // Not expecting to be null
        if (repaymentScheduleDetails != null) {
          final Integer repayEvery = repaymentScheduleDetails.getRepayEvery();
          final String frequency = CalendarUtils
              .getMeetingFrequencyFromPeriodFrequencyType(
                  repaymentScheduleDetails.getRepaymentPeriodFrequencyType());
          boolean isSkipRepaymentOnFirstMonth = false;
          int numberOfDays = 0;
          boolean isSkipRepaymentOnFirstMonthEnabled = this.configurationDomainService
              .isSkippingMeetingOnFirstDayOfMonthEnabled();
          if (isSkipRepaymentOnFirstMonthEnabled) {
            numberOfDays = configurationDomainService.retrievePeriodInNumberOfDaysForSkipMeetingDate()
                .intValue();
          }
          calculatedRepaymentsStartingFromDate = CalendarUtils.getFirstRepaymentMeetingDate(
              calendar, actualDisbursementDate,
              repayEvery, frequency, isSkipRepaymentOnFirstMonth, numberOfDays);
        }
      }
    }
    return calculatedRepaymentsStartingFromDate;
  }

  private LocalDate generateCalculatedRepaymentStartDate(
      final CalendarHistoryDataWrapper calendarHistoryDataWrapper,
      LocalDate actualDisbursementDate, Loan loan) {
    final LoanProductRelatedDetail repaymentScheduleDetails = loan.repaymentScheduleDetail();
    final WorkingDays workingDays = this.workingDaysRepository.findOne();
    LocalDate calculatedRepaymentsStartingFromDate = null;

    List<CalendarHistory> historyList = calendarHistoryDataWrapper.getCalendarHistoryList();

    if (historyList != null && !historyList.isEmpty()) {
      if (repaymentScheduleDetails != null) {
        final Integer repayEvery = repaymentScheduleDetails.getRepayEvery();
        final String frequency = CalendarUtils
            .getMeetingFrequencyFromPeriodFrequencyType(
                repaymentScheduleDetails.getRepaymentPeriodFrequencyType());
        boolean isSkipRepaymentOnFirstMonth = false;
        int numberOfDays = 0;
        boolean isSkipRepaymentOnFirstMonthEnabled = this.configurationDomainService.isSkippingMeetingOnFirstDayOfMonthEnabled();
        if (isSkipRepaymentOnFirstMonthEnabled) {
          numberOfDays = configurationDomainService.retrievePeriodInNumberOfDaysForSkipMeetingDate()
              .intValue();
        }
        calculatedRepaymentsStartingFromDate = CalendarUtils.getNextRepaymentMeetingDate(
            historyList.getFirst().getRecurrence(),
            historyList.getFirst().getStartDateLocalDate(), actualDisbursementDate, repayEvery,
            frequency, workingDays,
            isSkipRepaymentOnFirstMonth, numberOfDays);
      }
    }
    return calculatedRepaymentsStartingFromDate;
  }

}
