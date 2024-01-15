package com.lipalater.loan.app.customer.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.customer.command.UpdateCustomerBlacklistCommand;
import com.lipalater.loan.domain.customer.model.CustomerBlacklist;
import com.lipalater.loan.domain.customer.repository.CustomerBlacklistRepository;
import com.lipalater.loan.domain.customer.repository.CustomerIdentificationRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.customer.blacklist.PutCustomerBlacklistRequest;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.customer.mapper.CustomerBlacklistMapper;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CUSTOMER_BLACKLIST, action = ActionName.UPDATE)
public class UpdateCustomerBlacklistCommandHandler implements
    CommandSourceHandler<UpdateCustomerBlacklistCommand, Result> {

  private final CustomerBlacklistRepository customerBlacklistRepository;

  private final CustomerIdentificationRepository customerIdentificationRepository;

  private final CustomerBlacklistMapper customerBlacklistMapper;

  @Override
  public SingleResponse<Result> processCommand(UpdateCustomerBlacklistCommand command) {
    PutCustomerBlacklistRequest putCustomerBlacklistRequest = command.getPutCustomerBlacklistRequest();

    CustomerBlacklist customerBlacklist = customerBlacklistRepository.findByIdentifierTypeAndDocumentKeyIgnoreCase(
        putCustomerBlacklistRequest.getIdentifierType(),
        putCustomerBlacklistRequest.getDocumentKey());

    CustomerBlacklist exist = customerBlacklistRepository.find(command.getId())
        .orElseThrow(
            () -> ExceptionFactory.notFound(EntityName.CUSTOMER_BLACKLIST, command.getId()));
    Assert.isTrue(customerBlacklist == null || customerBlacklist.getId().equals(exist.getId()),
        "The blacklist type value has already been taken");

    Optional.ofNullable(
        customerIdentificationRepository.findByIdentifierTypeAndDocumentKeyIgnoreCase(
            putCustomerBlacklistRequest.getIdentifierType(),
            putCustomerBlacklistRequest.getDocumentKey())).ifPresent(c -> {
      putCustomerBlacklistRequest.setCustomerId(c.getCustomer().getId());
      putCustomerBlacklistRequest.setDisplayName(c.getCustomer().getDisplayName());
    });

    CustomerBlacklist domain = customerBlacklistMapper.putRequestToDomain(
        putCustomerBlacklistRequest);
    domain.setId(command.getId());

    return SingleResponse.of(Result.builder().resourceId(
            customerBlacklistRepository.save(domain
                )
                .getId())
        .build());
  }
}
