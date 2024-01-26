package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.domain.loan.guarantor.entity.Guarantor;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuarantorJpaRepository extends JpaRepository<Guarantor, Long> {

  List<Guarantor> findByLoan_Id(Long loanId);
}
