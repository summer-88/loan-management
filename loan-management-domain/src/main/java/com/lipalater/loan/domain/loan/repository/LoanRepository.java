package com.lipalater.loan.domain.loan.repository;

import com.lipalater.loan.domain.loan.model.Loan;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.LoanListByStatusQry;
import com.lipalater.loan.dto.LoanListQry;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;

public interface LoanRepository extends BaseRepository<Loan,Integer> {

    PageResponse<Loan> findByStatus(LoanListByStatusQry loanListByStatusQry, PageQuery pageQuery);

    PageResponse<Loan> findAll(LoanListQry loanListQry, PageQuery pageQuery);
}
