package com.lipalater.loan.app.customer.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.customer.command.CreateCustomerBlacklistCommand;
import com.lipalater.loan.domain.customer.model.CustomerBlacklist;
import com.lipalater.loan.domain.customer.repository.CustomerBlacklistRepository;
import com.lipalater.loan.domain.customer.repository.CustomerIdentificationRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.dto.customer.blacklist.PostCustomerBlacklistRequest;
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
@CommandType(entity = EntityName.CUSTOMER_BLACKLIST, action = ActionName.CREATE)
public class CreateCustomerBlacklistCommandHandler implements
    CommandSourceHandler<CreateCustomerBlacklistCommand, Result> {

  private final CustomerBlacklistRepository customerBlacklistRepository;

  private final CustomerIdentificationRepository customerIdentificationRepository;

  private final CustomerBlacklistMapper customerBlacklistMapper;

  @Override
  public SingleResponse<Result> processCommand(CreateCustomerBlacklistCommand command) {
    PostCustomerBlacklistRequest postCustomerBlacklistRequest = command.getPostCustomerBlacklistRequest();

    CustomerBlacklist customerBlacklist = customerBlacklistRepository.findByIdentifierTypeAndDocumentKeyIgnoreCase(
        postCustomerBlacklistRequest.getIdentifierType(),
        postCustomerBlacklistRequest.getDocumentKey());

    Assert.isTrue(customerBlacklist == null, "The blacklist type value has already been taken");

    Optional.ofNullable(
        customerIdentificationRepository.findByIdentifierTypeAndDocumentKeyIgnoreCase(
            postCustomerBlacklistRequest.getIdentifierType(),
            postCustomerBlacklistRequest.getDocumentKey())).ifPresent(c -> {
      postCustomerBlacklistRequest.setCustomerId(c.getCustomer().getId());
      postCustomerBlacklistRequest.setDisplayName(c.getCustomer().getDisplayName());
    });

    return SingleResponse.of(Result.builder().resourceId(
            customerBlacklistRepository.save(
                    customerBlacklistMapper.postRequestToDomain(postCustomerBlacklistRequest))
                .getId())
        .build());
  }
}
