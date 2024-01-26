package com.lipalater.loan.infrastructure.calendar;

import com.lipalater.loan.domain.calendar.domain.CalendarInstance;
import com.lipalater.loan.domain.calendar.repository.CalendarInstanceRepository;
import com.lipalater.loan.infrastructure.calendar.repository.CalendarInstanceJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CalendarInstanceRepositoryImpl implements CalendarInstanceRepository {

  private final CalendarInstanceJpaRepository calendarInstanceJpaRepository;

  @Override
  public CalendarInstance save(CalendarInstance calendarInstance) {
    return calendarInstanceJpaRepository.saveAndFlush(calendarInstance);
  }

  @Override
  public Optional<CalendarInstance> find(Long id) {
    return calendarInstanceJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    return id;
  }

  @Override
  public CalendarInstance findByEntityIdAndEntityTypeId(Long entityId, Integer entityTypeId) {
    return calendarInstanceJpaRepository.findByEntityIdAndEntityTypeId(entityId, entityTypeId);
  }

  @Override
  public CalendarInstance findByEntityIdAndEntityTypeIdAndCalendarTypeId(Long entityId,
      Integer entityTypeId, Integer calendarTypeId) {
    return calendarInstanceJpaRepository
        .findByEntityIdAndEntityTypeIdAndCalendarTypeId(entityId, entityTypeId, calendarTypeId);
  }
}
