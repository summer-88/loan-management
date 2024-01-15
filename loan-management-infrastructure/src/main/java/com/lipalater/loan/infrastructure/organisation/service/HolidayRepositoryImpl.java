package com.lipalater.loan.infrastructure.organisation.service;

import com.lipalater.loan.domain.organisation.holiday.domain.Holiday;
import com.lipalater.loan.domain.organisation.holiday.repository.HolidayRepository;
import com.lipalater.loan.infrastructure.organisation.repository.HolidayJpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class HolidayRepositoryImpl implements HolidayRepository {

  private final HolidayJpaRepository holidayJpaRepository;

  @Override
  public List<Holiday> findByOfficeIdAndGreaterThanDate(Long officeId, LocalDate date,
      Integer status) {
    return holidayJpaRepository.findByOfficeIdAndGreaterThanDate(officeId, date, status);
  }

  @Override
  public Holiday save(Holiday holiday) {
    return holidayJpaRepository.saveAndFlush(holiday);
  }

  @Override
  public Optional<Holiday> find(Long id) {
    return holidayJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    return id;
  }
}
