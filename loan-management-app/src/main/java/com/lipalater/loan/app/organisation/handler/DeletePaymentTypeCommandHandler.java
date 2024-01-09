package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.DeletePaymentTypeCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.organisation.repository.PaymentTypeRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.PAYMENT_TYPE, action = ActionName.DELETE)
public class DeletePaymentTypeCommandHandler implements
    CommandSourceHandler<DeletePaymentTypeCommand, Result> {

  private final PaymentTypeRepository paymentTypeRepository;

  @Override
  public SingleResponse<Result> processCommand(DeletePaymentTypeCommand cmd) {
    PaymentType paymentType = paymentTypeRepository.find(cmd.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.PAYMENT_TYPE, cmd.getId()));

    paymentTypeRepository.delete(paymentType.getId());

    return SingleResponse.of(Result.builder().resourceId(paymentType.getId()).build());
  }
}
