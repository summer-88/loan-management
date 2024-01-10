package com.lipalater.loan.app.customer.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.customer.command.DeleteCustomerBlacklistCommand;
import com.lipalater.loan.domain.customer.repository.CustomerBlacklistRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CUSTOMER_BLACKLIST, action = ActionName.DELETE)
public class DeleteCustomerBlacklistCommandHandler implements
    CommandSourceHandler<DeleteCustomerBlacklistCommand, Result> {

  private final CustomerBlacklistRepository customerBlacklistRepository;

  @Override
  public SingleResponse<Result> processCommand(DeleteCustomerBlacklistCommand command) {
    customerBlacklistRepository.delete(command.getId());
    return SingleResponse.of(Result.builder().resourceId(command.getId()).build());
  }
}
