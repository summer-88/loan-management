package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.app.loan.command.FundCreateCommand;
import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.domain.loan.repository.FundRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FundCreateCmdExe extends SynchronousCommandExecutor<FundCreateCommand, Result> {

  private final FundRepository fundRepository;

  @Override
  public SingleResponse<Result> handler(FundCreateCommand cmd) {
    Fund fund = new Fund();
    fund.setName(cmd.getName());
    return SingleResponse.of(
        Result.builder().resourceId(fundRepository.save(fund).getId()).build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.CREATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.FUND;
  }
}
