package com.lipalater.loan.domain.loan.account.repository;

import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.loan.account.LoanQry;
import com.lipalater.loan.dto.product.loan.LoanListByStatusQry;
import com.lipalater.loan.dto.product.loan.LoanListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.Optional;

public interface LoanRepository extends BaseRepository<Loan, Long> {

  PageResponse<Loan> findByStatus(LoanListByStatusQry loanListByStatusQry);

  PageResponse<Loan> findAll(LoanListQry loanListQry);

  Optional<Loan> findByExternalId(String externalId);

  PageResponse<Loan> findPage(LoanQry loanQry);
}
