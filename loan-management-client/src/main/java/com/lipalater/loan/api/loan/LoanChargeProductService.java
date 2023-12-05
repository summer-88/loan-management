package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.PostChargesRequest;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface LoanChargeProductService {
  SingleResponse<Result> create(PostChargesRequest postChargesRequest);
}
