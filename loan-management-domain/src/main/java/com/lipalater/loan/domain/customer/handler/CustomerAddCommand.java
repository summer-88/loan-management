package com.lipalater.loan.domain.customer.handler;

import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.shared.Command;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class CustomerAddCommand implements Command {
    private Customer customer;
}
