package com.lipalater.loan.app.customer.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.customer.command.CreateCustomerCommand;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.customer.repository.CustomerRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.dto.customer.info.PostCustomerRequest;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.customer.mapper.CustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CUSTOMER, action = ActionName.CREATE)
public class CreateCustomerCommandHandler implements
    CommandSourceHandler<CreateCustomerCommand, Result> {

  private final CustomerRepository customerRepository;

  private final CustomerMapper customerMapper;

  @Override
  public SingleResponse<Result> processCommand(CreateCustomerCommand command) {
    PostCustomerRequest postCustomerRequest = command.getPostCustomerRequest();

    Customer customerByPhoneNumber = customerRepository.findByPhoneNumber(
        postCustomerRequest.getPhoneNumber());
    Assert.isTrue(customerByPhoneNumber == null, "Customer phone number already exists");

    Customer customerByEmail = customerRepository.findByEmail(postCustomerRequest.getEmail());
    Assert.isTrue(customerByEmail == null, "Customer email already exists");

    return SingleResponse.of(Result.builder().resourceId(
            customerRepository.save(
                    customerMapper.postRequestToDomain(postCustomerRequest))
                .getId())
        .build());
  }
}
