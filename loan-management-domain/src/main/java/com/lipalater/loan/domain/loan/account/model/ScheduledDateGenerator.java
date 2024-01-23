package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.calendar.domain.Calendar;
import com.lipalater.loan.domain.loan.account.data.HolidayDetailDTO;
import com.lipalater.loan.domain.organisation.workingdays.data.AdjustedDateDetailsDTO;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import java.time.LocalDate;


public interface ScheduledDateGenerator {

  LocalDate getLastRepaymentDate(LoanApplicationTerms loanApplicationTerms,
      HolidayDetailDTO holidayDetailDTO);

  LocalDate idealDisbursementDateBasedOnFirstRepaymentDate(
      PeriodFrequencyType repaymentPeriodFrequencyType, int repaidEvery,
      LocalDate firstRepaymentDate, Calendar loanCalendar, HolidayDetailDTO holidayDetailDTO,
      LoanApplicationTerms loanApplicationTerms);

  LocalDate generateNextRepaymentDate(LocalDate lastRepaymentDate,
      LoanApplicationTerms loanApplicationTerms, boolean isFirstRepayment);

  AdjustedDateDetailsDTO adjustRepaymentDate(LocalDate dueRepaymentPeriodDate,
      LoanApplicationTerms loanApplicationTerms,
      HolidayDetailDTO holidayDetailDTO);

  LocalDate getRepaymentPeriodDate(PeriodFrequencyType frequency, int repaidEvery,
      LocalDate startDate);

  Boolean isDateFallsInSchedule(PeriodFrequencyType frequency, int repaidEvery, LocalDate startDate,
      LocalDate date);

  LocalDate generateNextScheduleDateStartingFromDisburseDate(LocalDate lastRepaymentDate,
      LoanApplicationTerms loanApplicationTerms,
      HolidayDetailDTO holidayDetailDTO);

  LocalDate generateNextScheduleDateStartingFromDisburseDateOrRescheduleDate(
      LocalDate lastRepaymentDate,
      LoanApplicationTerms loanApplicationTerms, HolidayDetailDTO holidayDetailDTO);
}
