package com.lipalater.loan.infrastructure.calendar;

import com.lipalater.loan.domain.calendar.domain.Calendar;
import com.lipalater.loan.domain.calendar.repository.CalendarRepository;
import com.lipalater.loan.infrastructure.calendar.repository.CalendarJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CalendarRepositoryImpl implements CalendarRepository {

  private final CalendarJpaRepository calendarJpaRepository;

  @Override
  public Calendar save(Calendar calendar) {
    return calendarJpaRepository.saveAndFlush(calendar);
  }

  @Override
  public Optional<Calendar> find(Long id) {
    return calendarJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    return id;
  }
}
