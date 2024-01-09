package com.lipalater.loan.app.loan.rate.handler;

import com.lipalater.loan.app.authentication.CustomUser;
import com.lipalater.loan.app.authentication.SecurityUtils;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.rate.command.UpdateRateCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.model.Rate;
import com.lipalater.loan.domain.loan.repository.RateRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.rate.PutRateRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.RATE, action = ActionName.UPDATE)
public class UpdateRateCommandHandler implements CommandSourceHandler<UpdateRateCommand, Result> {

  private final RateRepository rateRepository;

  @Override
  public SingleResponse<Result> processCommand(UpdateRateCommand command) {
    CustomUser currentUser = SecurityUtils.getCurrentUser();
    Long userId = null;
    if (currentUser != null) {
      userId = currentUser.getId();
    }
    PutRateRequest putRateRequest = command.getPutRateRequest();
    Rate rate = rateRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.RATE, command.getId()));
    rate.update(putRateRequest.getName(), putRateRequest.getPercentage(),
        putRateRequest.getProductApply(), putRateRequest.getActive(), userId);
    rateRepository.save(rate);
    return SingleResponse.of(Result.builder().resourceId(rate.getId()).build());
  }

}
