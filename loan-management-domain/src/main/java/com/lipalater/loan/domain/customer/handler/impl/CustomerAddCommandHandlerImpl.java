package com.lipalater.loan.domain.customer.handler.impl;

import com.lipalater.loan.domain.customer.gateway.CustomerGateway;
import com.lipalater.loan.domain.customer.handler.CustomerAddCommand;
import com.lipalater.loan.domain.customer.handler.CustomerCommandHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class CustomerAddCommandHandlerImpl implements CustomerCommandHandler<CustomerAddCommand> {

    private final CustomerGateway customerGateway;

    @Override
    public void execute(CustomerAddCommand command) {

        customerGateway.save(command.getCustomer());
    }
}
