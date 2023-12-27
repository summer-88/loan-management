package com.lipalater.loan.app.command.service;

import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.io.Serializable;

public interface CommandProcessingService<C extends Command,R extends Serializable> {

    SingleResponse<R> processAndLogCommand(C c);

    SingleResponse<R> logCommand(C c);

    boolean validateCommand(C c);

}
