package com.lipalater.loan.app.customer.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.customer.command.DeleteCustomerIdentificationCommand;
import com.lipalater.loan.domain.customer.repository.CustomerIdentificationRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CUSTOMER_IDENTIFICATION, action = ActionName.DELETE)
public class DeleteCustomerIdentificationCommandHandler implements
    CommandSourceHandler<DeleteCustomerIdentificationCommand, Result> {

  private final CustomerIdentificationRepository customerIdentificationRepository;

  @Override
  public SingleResponse<Result> processCommand(DeleteCustomerIdentificationCommand command) {
    customerIdentificationRepository.delete(command.getId());
    return SingleResponse.of(Result.builder().resourceId(command.getId()).build());
  }
}
