package com.lipalater.loan.domain.customer.gateway;

import com.lipalater.loan.domain.customer.model.Customer;

public interface CustomerGateway {
    Customer getById(Integer customerId);

}