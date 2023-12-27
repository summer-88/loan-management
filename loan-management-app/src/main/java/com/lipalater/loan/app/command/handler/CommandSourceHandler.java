package com.lipalater.loan.app.command.handler;

import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.io.Serializable;

public interface CommandSourceHandler<C extends Command,R extends Serializable> {

    SingleResponse<R> processCommand(C command);

}
