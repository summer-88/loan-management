package com.lipalater.loan.domain.customer.handler;

import com.lipalater.loan.domain.customer.model.Customer;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class CustomerAddCommand {

  private Customer customer;
}
