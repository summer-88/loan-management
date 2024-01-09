package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.UpdatePaymentTypeCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.organisation.repository.PaymentTypeRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.paymenttype.PutPaymentTypeRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.PaymentTypeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.PAYMENT_TYPE, action = ActionName.UPDATE)
public class UpdatePaymentTypeCommandHandler implements
    CommandSourceHandler<UpdatePaymentTypeCommand, Result> {

  private final PaymentTypeRepository paymentTypeRepository;

  private final PaymentTypeMapper paymentTypeMapper;

  @Override
  public SingleResponse<Result> processCommand(UpdatePaymentTypeCommand command) {
    PutPaymentTypeRequest putPaymentTypeRequest = command.getPutPaymentTypeRequest();
    PaymentType paymentType = paymentTypeRepository.findByNameIgnoreCase(
        putPaymentTypeRequest.getName());

    PaymentType exist = paymentTypeRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.PAYMENT_TYPE, command.getId()));
    Assert.isTrue(paymentType == null || paymentType.getId().equals(exist.getId()),
        "Payment type already exists");

    PaymentType domain = paymentTypeMapper.putRequestToDomain(putPaymentTypeRequest);
    domain.setId(command.getId());
    return SingleResponse.of(
        Result.builder().resourceId(paymentTypeRepository.save(domain).getId()).build());
  }
}
