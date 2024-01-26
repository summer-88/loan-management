package com.lipalater.loan.app.loan.guarantor;

import com.lipalater.loan.api.loan.GuarantorService;
import com.lipalater.loan.app.loan.executor.GuarantorQueryExecutor;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.account.LoanGuarantorDto;
import com.lipalater.loan.dto.loan.guarantor.PostGuarantorRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GuarantorServiceImpl implements GuarantorService {

  private final GuarantorQueryExecutor guarantorQueryExecutor;

  @Override
  public SingleResponse<Result> createGuarantor(Long loanId, PostGuarantorRequest request) {
    return null;
  }

  @Override
  public MultiResponse<LoanGuarantorDto> retrieveLoanGuarantor(Long id) {
    return MultiResponse.of(guarantorQueryExecutor.findByLoanId(id));
  }
}
