package com.lipalater.loan.infrastructure.organisation.service;

import com.lipalater.loan.domain.organisation.holiday.domain.Holiday;
import com.lipalater.loan.domain.organisation.holiday.repository.HolidayRepository;
import com.lipalater.loan.infrastructure.organisation.mapper.HolidayMapper;
import com.lipalater.loan.infrastructure.organisation.repository.HolidayJpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class HolidayRepositoryImpl implements HolidayRepository {

  private final HolidayJpaRepository holidayJpaRepository;
  private final HolidayMapper holidayMapper;

  @Override
  public List<Holiday> findByOfficeIdAndGreaterThanDate(Long officeId, LocalDate date,
      Integer status) {
    return holidayJpaRepository.findByOfficeIdAndGreaterThanDate(officeId, date, status).stream()
        .map(holidayMapper::toDomain).collect(Collectors.toList());
  }

  @Override
  public Holiday save(Holiday holiday) {
    holidayMapper.updateDomain(holidayJpaRepository.saveAndFlush(holidayMapper.toEntity(holiday)),
        holiday);
    return holiday;
  }

  @Override
  public Optional<Holiday> find(Long id) {
    return holidayJpaRepository.findById(id).map(holidayMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    return id;
  }
}
