package com.lipalater.loan.domain.organisation.workingdays.repository;

import com.lipalater.loan.domain.organisation.workingdays.domain.WorkingDays;
import com.lipalater.loan.domain.shared.BaseRepository;

public interface WorkingDaysRepository extends BaseRepository<WorkingDays, Long> {

  WorkingDays findOne();
}
