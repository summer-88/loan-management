package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.loan.product.LoanChargeProductDto;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface LoanChargeProductService {
  SingleResponse<LoanChargeProductDto> create(LoanChargeProductDto loanChargeProductDto);
}
