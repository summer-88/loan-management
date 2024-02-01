package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.account.LoanAccountDto;
import com.lipalater.loan.dto.loan.account.LoanAccountHistoryDto;
import com.lipalater.loan.dto.loan.account.LoanQry;
import com.lipalater.loan.dto.loan.enums.LoanStatus;
import com.lipalater.loan.dto.shared.PageResponse;
import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoanQueryExecutor {

  private final LoanRepository loanRepository;

  public PageResponse<Loan> findAll(LoanQry loanQry) {
    return loanRepository.findPage(loanQry);
  }

  public Loan find(Long id) {
    return loanRepository.find(id)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN, id));
  }

  public LoanAccountHistoryDto getLoanAccountHistory(Long id) {
    Loan loan = loanRepository.getSimpleLoanFromId(id);

    List<Loan> clientLoans = loanRepository.getSimpleLoanListFromClientId(loan.getClientId()).stream().filter(l -> l.getId() != id && l.getLoanStatus().equals(
        LoanStatus.ACTIVE)).toList();

    LoanAccountHistoryDto loanAccountHistoryDto = new LoanAccountHistoryDto();
    loanAccountHistoryDto.setLoansTotalBalance(clientLoans.stream().map(l -> l.getSummary().getTotalOutstanding()).reduce(
        BigDecimal.ZERO, BigDecimal::add));
    loanAccountHistoryDto.setLoanProductCycle(1 + clientLoans.size());
    loanAccountHistoryDto.setLoans(clientLoans.stream().map(l -> {
      LoanAccountDto loanAccountDto = new LoanAccountDto();
      loanAccountDto.setAccountNo(l.getAccountNumber());
      loanAccountDto.setProductName(l.getLoanProduct().getName());
      loanAccountDto.setOutstanding(l.getSummary().getTotalOutstanding());
      loanAccountDto.setDisburseDate(l.getDisbursementDate());
      loanAccountDto.setStatus(l.getLoanStatus().name());
      return loanAccountDto;
    }).toList());

    return loanAccountHistoryDto;
  }
}
