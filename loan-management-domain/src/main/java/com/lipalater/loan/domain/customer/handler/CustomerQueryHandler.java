package com.lipalater.loan.domain.customer.handler;

import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.dto.customer.info.CustomerListQry;
import com.lipalater.loan.dto.shared.PageResponse;

public interface CustomerQueryHandler {

  Customer getById(Long id);

  PageResponse<Customer> findAll(CustomerListQry customerListQry);
}
