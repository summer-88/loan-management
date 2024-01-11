package com.lipalater.loan.infrastructure.calendar;

import com.lipalater.loan.domain.calendar.domain.Calendar;
import com.lipalater.loan.domain.calendar.repository.CalendarRepository;
import com.lipalater.loan.infrastructure.calendar.mapper.CalendarMapper;
import com.lipalater.loan.infrastructure.calendar.repository.CalendarJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CalendarRepositoryImpl implements CalendarRepository {

  private final CalendarJpaRepository calendarJpaRepository;
  private final CalendarMapper calendarMapper;

  @Override
  public Calendar save(Calendar calendar) {
    calendarMapper.updateDomain(
        calendarJpaRepository.saveAndFlush(calendarMapper.toEntity(calendar)),
        calendar);
    return calendar;
  }

  @Override
  public Optional<Calendar> find(Long id) {
    return calendarJpaRepository.findById(id).map(calendarMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    return id;
  }
}
