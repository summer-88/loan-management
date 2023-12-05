package com.lipalater.loan.app.loan;

import com.lipalater.loan.api.loan.LoanChargeProductService;
import com.lipalater.loan.app.loan.command.LoanChargeProductCreateCommand;
import com.lipalater.loan.app.loan.executor.LoanChargeProductCreateCmdExe;
import com.lipalater.loan.app.loan.mapper.LoanChargeProductMapper;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.PostChargesRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoanChargeProductServiceImpl implements LoanChargeProductService {

  private final LoanChargeProductCreateCmdExe loanChargeProductCreateCmdExe;

  private final LoanChargeProductMapper loanChargeProductMapper;

  @Override
  public SingleResponse<Result> create(PostChargesRequest postChargesRequest) {
    LoanChargeProductCreateCommand loanChargeProductCreateCommand = loanChargeProductMapper.postRequestToCommand(
        postChargesRequest);
    return loanChargeProductCreateCmdExe.execute(loanChargeProductCreateCommand);
  }
}
