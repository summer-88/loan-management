package com.lipalater.loan.domain.customer.gateway;

import com.lipalater.loan.domain.customer.Customer;

public interface CustomerGateway {
    Customer getByById(String customerId);
}
