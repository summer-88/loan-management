package com.lipalater.loan.infrastructure.loan.service;

import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.organisation.workingdays.domain.WorkingDays;
import com.lipalater.loan.domain.organisation.workingdays.repository.WorkingDaysRepository;
import com.lipalater.loan.infrastructure.loan.mapper.WorkingDaysMapper;
import com.lipalater.loan.infrastructure.loan.repository.WorkingDaysJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class WorkingDaysRepositoryImpl implements WorkingDaysRepository {

  private final WorkingDaysJpaRepository workingDaysJpaRepository;
  private final WorkingDaysMapper workingDaysMapper;

  @Override
  public WorkingDays save(WorkingDays workingDays) {
    workingDaysMapper.updateDomain(
        workingDaysJpaRepository.saveAndFlush(workingDaysMapper.toEntity(workingDays)),
        workingDays);
    return workingDays;
  }

  @Override
  public Optional<WorkingDays> find(Long id) {
    return workingDaysJpaRepository.findById(id).map(workingDaysMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    return id;
  }

  @Override
  public WorkingDays findOne() {
    return workingDaysJpaRepository.findAll().stream().findFirst().map(workingDaysMapper::toDomain)
        .orElseThrow(
            () -> new NotFoundException("Must configure the Working days for the organisation."));
  }
}
