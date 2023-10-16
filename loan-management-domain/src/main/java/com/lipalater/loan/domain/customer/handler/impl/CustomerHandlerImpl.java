package com.lipalater.loan.domain.customer.handler.impl;

import com.lipalater.loan.domain.customer.gateway.CustomerGateway;
import com.lipalater.loan.domain.customer.handler.CustomerHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomerHandlerImpl implements CustomerHandler {

    private final CustomerGateway customerRepository;


}
