package com.lipalater.loan.app.command.service;

import com.lipalater.loan.app.command.provider.CommandHandlerProvider;
import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.io.Serializable;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SynchronousCommandProcessingService<C extends Command, R extends Serializable> implements
    CommandProcessingService<C, R> {

  private final CommandHandlerProvider<C, R> commandHandlerProvider;

  @Override
  public SingleResponse<R> processAndLogCommand(C c) {

    return commandHandlerProvider.getHandler(c.getEntityName(), c.getActionName())
        .processCommand(c);
  }

  @Override
  public SingleResponse<R> logCommand(C c) {
    return null;
  }

  @Override
  public boolean validateCommand(C c) {
    return false;
  }
}
