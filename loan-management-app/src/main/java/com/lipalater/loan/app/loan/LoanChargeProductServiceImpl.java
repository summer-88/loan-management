package com.lipalater.loan.app.loan;

import com.lipalater.loan.api.loan.LoanChargeProductService;
import com.lipalater.loan.app.loan.command.LoanChargeProductCreateCommand;
import com.lipalater.loan.app.loan.executor.LoanChargeProductCreateCmdExe;
import com.lipalater.loan.dto.loan.product.LoanChargeProductDto;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoanChargeProductServiceImpl implements LoanChargeProductService {

  private final LoanChargeProductCreateCmdExe loanChargeProductCreateCmdExe;
  @Override
  public SingleResponse<LoanChargeProductDto> create(LoanChargeProductDto loanChargeProductDto) {
    return loanChargeProductCreateCmdExe.execute(new LoanChargeProductCreateCommand());
  }
}
