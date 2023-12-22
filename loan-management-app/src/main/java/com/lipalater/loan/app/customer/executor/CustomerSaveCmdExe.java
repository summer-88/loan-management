package com.lipalater.loan.app.customer.executor;


import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.customer.repository.CustomerRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.dto.customer.info.CustomerSaveCmd;
import com.lipalater.loan.infrastructure.customer.mapper.CustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class CustomerSaveCmdExe {

  private final CustomerRepository customerRepository;

  private final CustomerMapper customerMapper;

  public Customer execute(CustomerSaveCmd customerSaveCmd) {
    Customer customerByPhoneNumber = customerRepository.findByPhoneNumber(
        customerSaveCmd.getPhoneNumber());
    Assert.isTrue(customerByPhoneNumber == null, "Customer phone number already exists");

    Customer customerByEmail = customerRepository.findByEmail(customerSaveCmd.getEmail());
    Assert.isTrue(customerByEmail == null, "Customer email already exists");

    return customerRepository.save(customerMapper.cmdToDomain(customerSaveCmd));
  }
}
