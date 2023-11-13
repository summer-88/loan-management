package com.lipalater.loan.domain.loan.handler.impl;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.handler.LoanService;
import com.lipalater.loan.domain.loan.model.Loan;
import com.lipalater.loan.domain.loan.repository.LoanRepository;
import com.lipalater.loan.dto.LoanListByStatusQry;
import com.lipalater.loan.dto.LoanListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;

    @Override
    public Integer save(Loan loan) {
        return loanRepository.save(loan).getId();
    }

    @Override
    public Loan findById(Integer id) {
        return loanRepository.find(id).orElseThrow(() -> ExceptionFactory.notFound("Loan not found", id));
    }

    @Override
    public PageResponse<Loan> findByStatus(LoanListByStatusQry loanListByStatusQry) {
        return loanRepository.findByStatus(loanListByStatusQry);
    }

    @Override
    public PageResponse<Loan> findAll(LoanListQry loanListQry) {
        return loanRepository.findAll(loanListQry);
    }
}
