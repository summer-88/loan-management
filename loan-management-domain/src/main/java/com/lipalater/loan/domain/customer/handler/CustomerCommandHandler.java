package com.lipalater.loan.domain.customer.handler;

import com.lipalater.loan.domain.shared.Command;

public interface CustomerCommandHandler<C extends Command> {

    void execute(C command);

}
