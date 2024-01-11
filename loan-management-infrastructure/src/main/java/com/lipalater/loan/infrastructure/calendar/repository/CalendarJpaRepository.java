package com.lipalater.loan.infrastructure.calendar.repository;

import com.lipalater.loan.infrastructure.calendar.entity.CalendarEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CalendarJpaRepository extends JpaRepository<CalendarEntity, Long> {

}