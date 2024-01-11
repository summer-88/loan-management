package com.lipalater.loan.infrastructure.calendar.repository;

import com.lipalater.loan.infrastructure.calendar.entity.CalendarInstanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CalendarInstanceJpaRepository extends JpaRepository<CalendarInstanceEntity, Long> {

}