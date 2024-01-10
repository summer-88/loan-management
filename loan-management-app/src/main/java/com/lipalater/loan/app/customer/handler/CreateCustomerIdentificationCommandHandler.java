package com.lipalater.loan.app.customer.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.customer.command.CreateCustomerIdentificationCommand;
import com.lipalater.loan.domain.customer.model.CustomerIdentification;
import com.lipalater.loan.domain.customer.repository.CustomerBlacklistRepository;
import com.lipalater.loan.domain.customer.repository.CustomerIdentificationRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.dto.customer.identification.PostCustomerIdentificationRequest;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.customer.mapper.CustomerIdentificationMapper;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CUSTOMER_IDENTIFICATION, action = ActionName.CREATE)
public class CreateCustomerIdentificationCommandHandler implements
    CommandSourceHandler<CreateCustomerIdentificationCommand, Result> {

  private final CustomerIdentificationRepository customerIdentificationRepository;

  private final CustomerBlacklistRepository customerBlacklistRepository;

  private final CustomerIdentificationMapper customerIdentificationMapper;

  @Override
  public SingleResponse<Result> processCommand(CreateCustomerIdentificationCommand command) {
    PostCustomerIdentificationRequest postCustomerIdentificationRequest = command.getPostCustomerIdentificationRequest();

    CustomerIdentification customerIdentification = customerIdentificationRepository.findByCustomerIdAndType(
        postCustomerIdentificationRequest.getCustomerId(),
        postCustomerIdentificationRequest.getIdentifierType());
    Assert.isTrue(customerIdentification == null,
        "The customer already has this identification type");

    customerIdentification = customerIdentificationRepository.findByIdentifierTypeAndDocumentKeyIgnoreCase(
        postCustomerIdentificationRequest.getIdentifierType(),
        postCustomerIdentificationRequest.getDocumentKey());
    Assert.isTrue(customerIdentification == null, "The type value has already been taken");

    Optional.ofNullable(customerBlacklistRepository.findByIdentifierTypeAndDocumentKeyIgnoreCase(
            postCustomerIdentificationRequest.getIdentifierType(),
            postCustomerIdentificationRequest.getDocumentKey()))
        .ifPresent(c -> {
          throw new BizException("This identifier is in the blacklist");
        });

    return SingleResponse.of(Result.builder().resourceId(
            customerIdentificationRepository.save(
                    customerIdentificationMapper.postRequestToDomain(postCustomerIdentificationRequest))
                .getId())
        .build());
  }
}
