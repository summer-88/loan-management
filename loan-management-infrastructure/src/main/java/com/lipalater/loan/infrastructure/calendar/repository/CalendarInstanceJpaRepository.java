package com.lipalater.loan.infrastructure.calendar.repository;

import com.lipalater.loan.domain.calendar.domain.CalendarInstance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CalendarInstanceJpaRepository extends JpaRepository<CalendarInstance, Long> {

  CalendarInstance findByEntityIdAndEntityTypeId(Long entityId, Integer entityTypeId);

  CalendarInstance findByEntityIdAndEntityTypeIdAndCalendarTypeId(Long entityId,
      Integer entityTypeId, Integer calendarTypeId);
}