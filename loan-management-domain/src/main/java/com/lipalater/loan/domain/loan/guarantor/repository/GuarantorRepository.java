package com.lipalater.loan.domain.loan.guarantor.repository;

import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.guarantor.entity.Guarantor;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.util.List;


public interface GuarantorRepository extends BaseRepository<Guarantor, Long> {


  Guarantor findByLoanAndId(Loan loan, Long id);

  List<Guarantor> findByLoan(Loan loan);

  List<Guarantor> findByLoanId(Long loanId);
}
