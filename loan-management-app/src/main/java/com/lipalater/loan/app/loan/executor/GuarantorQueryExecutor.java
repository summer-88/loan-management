package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.domain.loan.guarantor.repository.GuarantorRepository;
import com.lipalater.loan.dto.loan.account.LoanGuarantorDto;
import com.lipalater.loan.infrastructure.loan.mapper.GuarantorMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GuarantorQueryExecutor {

  private final GuarantorMapper guarantorMapper;

  private final GuarantorRepository guarantorRepository;

  public List<LoanGuarantorDto> findByLoanId(Long loanId) {
    return guarantorMapper.toDtoList(
        guarantorRepository.findByLoanId(loanId));
  }
}
