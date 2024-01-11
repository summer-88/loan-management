package com.lipalater.loan.domain.organisation.holiday.repository;

import com.lipalater.loan.domain.organisation.holiday.domain.Holiday;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.time.LocalDate;
import java.util.List;

public interface HolidayRepository extends BaseRepository<Holiday, Long> {

  List<Holiday> findByOfficeIdAndGreaterThanDate(Long officeId, LocalDate date, Integer status);
}
