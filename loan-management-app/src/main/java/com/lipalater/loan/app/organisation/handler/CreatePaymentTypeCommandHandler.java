package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.CreatePaymentTypeCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.organisation.repository.PaymentTypeRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.paymenttype.PostPaymentTypeRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.PaymentTypeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.PAYMENT_TYPE, action = ActionName.CREATE)
public class CreatePaymentTypeCommandHandler implements
    CommandSourceHandler<CreatePaymentTypeCommand, Result> {

  private final PaymentTypeRepository paymentTypeRepository;

  private final PaymentTypeMapper paymentTypeMapper;

  @Override
  public SingleResponse<Result> processCommand(CreatePaymentTypeCommand command) {
    PostPaymentTypeRequest postPaymentTypeRequest = command.getPostPaymentTypeRequest();

    PaymentType paymentType = paymentTypeRepository.findByNameIgnoreCase(
        postPaymentTypeRequest.getName());
    Assert.isTrue(paymentType == null, "Payment type already exists");

    return SingleResponse.of(Result.builder().resourceId(
            paymentTypeRepository.save(paymentTypeMapper.postRequestToDomain(postPaymentTypeRequest))
                .getId())
        .build());
  }
}
