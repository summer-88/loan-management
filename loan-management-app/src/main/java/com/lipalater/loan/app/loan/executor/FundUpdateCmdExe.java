package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.app.loan.command.FundUpdateCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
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
public class FundUpdateCmdExe extends SynchronousCommandExecutor<FundUpdateCommand, Result> {

  private final FundRepository fundRepository;

  @Override
  public SingleResponse<Result> handler(FundUpdateCommand cmd) {
    Fund fund = fundRepository.find(cmd.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.FUND, cmd.getId()));
    fund.setName(cmd.getName());
    return SingleResponse.of(Result.builder().resourceId(fund.getId()).build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.UPDATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.FUND;
  }
}
