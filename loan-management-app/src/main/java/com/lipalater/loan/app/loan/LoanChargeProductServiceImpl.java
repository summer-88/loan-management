package com.lipalater.loan.app.loan;

import com.lipalater.loan.api.loan.LoanChargeProductService;
import com.lipalater.loan.app.loan.command.LoanChargeProductCreateCommand;
import com.lipalater.loan.app.loan.executor.LoanChargeProductCreateCmdExe;
import com.lipalater.loan.app.loan.mapper.LoanChargeProductMapper;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.LoanChargeProductDto;
import com.lipalater.loan.dto.loan.product.PostChargesRequest;
import com.lipalater.loan.dto.loan.product.PutChargesRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoanChargeProductServiceImpl implements LoanChargeProductService {

  private final LoanChargeProductCreateCmdExe loanChargeProductCreateCmdExe;

  private final LoanChargeProductMapper loanChargeProductMapper;

  @Override
  public SingleResponse<LoanChargeProductDto> retrieveCharge(Long chargeId) {
    return null;
  }

  @Override
  public SingleResponse<Result> createCharge(PostChargesRequest postChargesRequest) {
    LoanChargeProductCreateCommand loanChargeProductCreateCommand = loanChargeProductMapper.postRequestToCommand(
        postChargesRequest);
    return loanChargeProductCreateCmdExe.execute(loanChargeProductCreateCommand);
  }

  @Override
  public SingleResponse<Result> updateCharge(Long chargeId, PutChargesRequest putChargesRequest) {
    return null;
  }

  @Override
  public SingleResponse<Result> deleteCharge(Long chargeId) {
    return null;
  }
}
