package com.lipalater.loan.app.loan;

import com.lipalater.loan.api.loan.ChargeProductService;
import com.lipalater.loan.app.loan.command.LoanChargeProductCreateCommand;
import com.lipalater.loan.app.loan.executor.LoanChargeProductCreateCmdExe;
import com.lipalater.loan.app.loan.mapper.LoanChargeProductMapper;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.ChargeProductDto;
import com.lipalater.loan.dto.loan.product.PostChargeProductRequest;
import com.lipalater.loan.dto.loan.product.PutChargeProductRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ChargeProductServiceImpl implements ChargeProductService {

  private final LoanChargeProductCreateCmdExe loanChargeProductCreateCmdExe;

  private final LoanChargeProductMapper loanChargeProductMapper;

  @Override
  public SingleResponse<ChargeProductDto> retrieveCharge(Long chargeId) {
    return null;
  }

  @Override
  public SingleResponse<Result> createCharge(PostChargeProductRequest postChargeProductRequest) {
    LoanChargeProductCreateCommand loanChargeProductCreateCommand = loanChargeProductMapper.postRequestToCommand(
        postChargeProductRequest);
    return loanChargeProductCreateCmdExe.execute(loanChargeProductCreateCommand);
  }

  @Override
  public SingleResponse<Result> updateCharge(Long chargeId, PutChargeProductRequest putChargeProductRequest) {
    return null;
  }

  @Override
  public SingleResponse<Result> deleteCharge(Long chargeId) {
    return null;
  }
}
