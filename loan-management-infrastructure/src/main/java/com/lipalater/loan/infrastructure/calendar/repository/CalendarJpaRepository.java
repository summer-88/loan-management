package com.lipalater.loan.infrastructure.calendar.repository;

import com.lipalater.loan.domain.calendar.domain.Calendar;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CalendarJpaRepository extends JpaRepository<Calendar, Long> {

}