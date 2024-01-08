package com.lipalater.loan.app.loan.fund.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.fund.command.UpdateFundCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.domain.loan.repository.FundRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.FUND, action = ActionName.UPDATE)
public class UpdateFundCommandHandler implements CommandSourceHandler<UpdateFundCommand, Result> {

  private final FundRepository fundRepository;

  @Override
  public SingleResponse<Result> processCommand(UpdateFundCommand command) {
    Fund fund = fundRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.FUND, command.getId()));
    fund.setName(command.getName());
    return SingleResponse.of(Result.builder().resourceId(fund.getId()).build());
  }

}
