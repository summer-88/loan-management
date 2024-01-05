package com.lipalater.loan.app.product.charge.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.product.charge.command.DeleteChargeProductCommand;
import com.lipalater.loan.domain.loan.product.repository.LoanChargeProductRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CHARGE_PRODUCT, action = ActionName.DELETE)
public class DeleteChargeProductCommandHandler implements
    CommandSourceHandler<DeleteChargeProductCommand, Result> {

  private final LoanChargeProductRepository loanChargeProductRepository;

  @Override
  public SingleResponse<Result> processCommand(DeleteChargeProductCommand cmd) {
    loanChargeProductRepository.delete(cmd.getId());
    return SingleResponse.of(Result.builder().resourceId(cmd.getId()).build());
  }


}
