package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.account.LoanGuarantorDto;
import com.lipalater.loan.dto.loan.guarantor.PostGuarantorRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface GuarantorService {

  SingleResponse<Result> createGuarantor(Long loanId, PostGuarantorRequest request);

  MultiResponse<LoanGuarantorDto> retrieveLoanGuarantor(Long id);
}
