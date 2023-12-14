package com.lipalater.loan.domain.customer.handler;

public interface CustomerCommandHandler<C> {

  void execute(C command);

}
