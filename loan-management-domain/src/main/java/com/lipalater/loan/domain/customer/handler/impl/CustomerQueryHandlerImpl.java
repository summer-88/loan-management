package com.lipalater.loan.domain.customer.handler.impl;

import com.lipalater.loan.domain.customer.repository.CustomerRepository;
import com.lipalater.loan.domain.customer.handler.CustomerQueryHandler;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomerQueryHandlerImpl implements CustomerQueryHandler {

    private final CustomerRepository customerRepository;

    @Override
    public Customer getById(Integer id) {
        return customerRepository.find(id).orElseThrow(() -> ExceptionFactory.notFound("customer", id));
    }

}
