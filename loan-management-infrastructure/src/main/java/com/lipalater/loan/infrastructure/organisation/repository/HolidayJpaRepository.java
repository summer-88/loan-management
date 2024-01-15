package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.domain.organisation.holiday.domain.Holiday;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface HolidayJpaRepository extends JpaRepository<Holiday, Long> {

  @Query("select holiday from Holiday holiday, IN(holiday.offices) office where (holiday.fromDate >= :date OR :date <= holiday.toDate) and holiday.status = :status and office.id = :officeId")
  List<Holiday> findByOfficeIdAndGreaterThanDate(@Param("officeId") Long officeId,
      @Param("date") LocalDate date, @Param("status") Integer status);
}