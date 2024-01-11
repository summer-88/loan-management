package com.lipalater.loan.infrastructure.calendar;

import com.lipalater.loan.domain.calendar.domain.CalendarInstance;
import com.lipalater.loan.domain.calendar.repository.CalendarInstanceRepository;
import com.lipalater.loan.infrastructure.calendar.mapper.CalendarInstanceMapper;
import com.lipalater.loan.infrastructure.calendar.repository.CalendarInstanceJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CalendarInstanceRepositoryImpl implements CalendarInstanceRepository {

  private final CalendarInstanceMapper calendarInstanceMapper;

  private final CalendarInstanceJpaRepository calendarInstanceJpaRepository;

  @Override
  public CalendarInstance save(CalendarInstance calendarInstance) {
    calendarInstanceMapper.updateDomain(
        calendarInstanceJpaRepository.saveAndFlush(
            calendarInstanceMapper.toEntity(calendarInstance)),
        calendarInstance);
    return calendarInstance;
  }

  @Override
  public Optional<CalendarInstance> find(Long id) {
    return calendarInstanceJpaRepository.findById(id).map(calendarInstanceMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    return id;
  }
}
