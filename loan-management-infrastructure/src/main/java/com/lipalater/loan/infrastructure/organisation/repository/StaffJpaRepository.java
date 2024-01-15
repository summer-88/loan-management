package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.domain.organisation.model.Staff;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface StaffJpaRepository extends JpaRepository<Staff, Long>,
    JpaSpecificationExecutor<Staff> {

  Optional<Staff> findByOfficeIdAndFirstNameIgnoreCaseAndLastNameIgnoreCase(
      Long officeId, String firstName, String lastName);

  List<Staff> findByOfficeId(Long officeId);

  List<Staff> findByOfficeIdAndIsLoanOfficer(Long officeId, Boolean isLoanOfficer);
}