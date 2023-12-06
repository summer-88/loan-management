package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.LoanChargeProductDto;
import com.lipalater.loan.dto.loan.product.PostChargesRequest;
import com.lipalater.loan.dto.loan.product.PutChargesRequest;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface LoanChargeProductService {

  SingleResponse<LoanChargeProductDto> retrieveCharge(Long chargeId);

  SingleResponse<Result> createCharge(PostChargesRequest postChargesRequest);

  SingleResponse<Result> updateCharge(Long chargeId, PutChargesRequest putChargesRequest);

  SingleResponse<Result> deleteCharge(Long chargeId);
}
