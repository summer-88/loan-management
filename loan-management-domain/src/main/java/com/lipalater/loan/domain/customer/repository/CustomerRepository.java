package com.lipalater.loan.domain.customer.repository;

import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;

public interface CustomerRepository extends BaseRepository<Customer, Integer> {

    PageResponse<Customer> page(PageQuery pageQuery);
}