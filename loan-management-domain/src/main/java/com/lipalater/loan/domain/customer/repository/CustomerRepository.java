package com.lipalater.loan.domain.customer.repository;

import com.lipalater.loan.domain.customer.model.Customer;

public interface CustomerRepository {
    Customer getById(Integer customerId);
}