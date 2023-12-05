package com.lipalater.loan.domain.customer.repository;

import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.customer.info.CustomerListQry;
import com.lipalater.loan.dto.shared.PageResponse;

public interface CustomerRepository extends BaseRepository<Customer, Long> {

  Customer findByPhoneNumber(String phoneNumber);

  Customer findByEmail(String email);

  PageResponse<Customer> findAll(CustomerListQry customerListQry);
}