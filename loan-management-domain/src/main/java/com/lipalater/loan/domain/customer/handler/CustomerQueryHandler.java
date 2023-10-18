package com.lipalater.loan.domain.customer.handler;

import com.lipalater.loan.domain.customer.model.Customer;

public interface CustomerQueryHandler {
    Customer getById(Integer id);
}
