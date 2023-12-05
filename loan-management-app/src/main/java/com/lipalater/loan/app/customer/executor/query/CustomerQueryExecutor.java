package com.lipalater.loan.app.customer.executor.query;

import com.lipalater.loan.domain.customer.handler.CustomerQueryHandler;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.dto.customer.info.CustomerListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class CustomerQueryExecutor {

  private final CustomerQueryHandler customerQueryHandler;

  public Customer execute(Long id) {
    return customerQueryHandler.getById(id);
  }

  public PageResponse<Customer> page(CustomerListQry customerListQry) {
    return customerQueryHandler.findAll(customerListQry);
  }
}
