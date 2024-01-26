package com.lipalater.loan.domain.calendar.repository;

import com.lipalater.loan.domain.calendar.domain.CalendarInstance;
import com.lipalater.loan.domain.shared.BaseRepository;

public interface CalendarInstanceRepository extends BaseRepository<CalendarInstance, Long> {

  CalendarInstance findByEntityIdAndEntityTypeId(Long entityId, Integer entityTypeId);

  CalendarInstance findByEntityIdAndEntityTypeIdAndCalendarTypeId(Long entityId,
      Integer entityTypeId, Integer calendarTypeId);
}
