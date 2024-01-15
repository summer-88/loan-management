package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.domain.organisation.model.Staff;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface StaffJpaRepository extends JpaRepository<Staff, Long>,
    JpaSpecificationExecutor<Staff> {

  Optional<Staff> findByOffice_IdAndFirstNameIgnoreCaseAndLastNameIgnoreCase(
      Long officeId, String firstName, String lastName);

  List<Staff> findByOffice_Id(Long officeId);

  List<Staff> findByOffice_IdAndIsLoanOfficer(Long officeId, Boolean isLoanOfficer);
}