package com.lipalater.loan.domain.customer.handler.impl;

import com.lipalater.loan.domain.customer.handler.CustomerQueryHandler;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.customer.repository.CustomerRepository;
import com.lipalater.loan.dto.customer.info.CustomerListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomerQueryHandlerImpl implements CustomerQueryHandler {

  private final CustomerRepository customerRepository;

  @Override
  public Customer getById(Long id) {
    return customerRepository.find(id).orElse(null);
  }

  @Override
  public PageResponse<Customer> findAll(CustomerListQry customerListQry) {
    return customerRepository.findAll(customerListQry);
  }
}
