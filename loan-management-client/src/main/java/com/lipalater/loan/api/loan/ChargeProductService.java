package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.charge.ChargeProductDto;
import com.lipalater.loan.dto.loan.charge.PostChargeProductRequest;
import com.lipalater.loan.dto.loan.charge.PutChargeProductRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface ChargeProductService {

  SingleResponse<ChargeProductDto> retrieveCharge(Long chargeId);

  MultiResponse<ChargeProductDto> retrieveAllCharges();

  SingleResponse<Result> createCharge(PostChargeProductRequest postChargeProductRequest);

  SingleResponse<Result> updateCharge(Long chargeId,
      PutChargeProductRequest putChargeProductRequest);

  SingleResponse<Result> deleteCharge(Long chargeId);
}
