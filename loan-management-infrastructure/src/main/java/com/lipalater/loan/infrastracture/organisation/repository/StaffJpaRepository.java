package com.lipalater.loan.infrastracture.organisation.repository;

import com.lipalater.loan.infrastracture.organisation.entity.StaffEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface StaffJpaRepository extends JpaRepository<StaffEntity, Long>,
    JpaSpecificationExecutor<StaffEntity> {

  Optional<StaffEntity> findByOfficeIdAndFirstNameIgnoreCaseAndLastNameIgnoreCase(
      Long officeId, String firstName, String lastName);

  List<StaffEntity> findByOfficeId(Long officeId);

  List<StaffEntity> findByOfficeIdAndIsLoanOfficer(Long officeId, Boolean isLoanOfficer);
}