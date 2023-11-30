package com.lipalater.loan.infrastracture.organisation.repository;

import com.lipalater.loan.infrastracture.organisation.entity.StaffEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface StaffJpaRepository extends JpaRepository<StaffEntity, Integer>,
    JpaSpecificationExecutor<StaffEntity> {
  Optional<StaffEntity> findByOfficeIdAndFirstNameIgnoreCaseAndLastNameIgnoreCase(
      Integer officeId, String firstName, String lastName);

  List<StaffEntity> findByOfficeId(Integer officeId);
}