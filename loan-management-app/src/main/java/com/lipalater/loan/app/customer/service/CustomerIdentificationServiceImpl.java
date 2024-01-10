package com.lipalater.loan.app.customer.service;

import com.lipalater.loan.api.customer.CustomerIdentificationService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.customer.command.CreateCustomerIdentificationCommand;
import com.lipalater.loan.app.customer.command.DeleteCustomerIdentificationCommand;
import com.lipalater.loan.dto.customer.identification.PostCustomerIdentificationRequest;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomerIdentificationServiceImpl implements CustomerIdentificationService {

  private final SynchronousCommandProcessingService<CreateCustomerIdentificationCommand, Result> create;

  private final SynchronousCommandProcessingService<DeleteCustomerIdentificationCommand, Result> delete;

  @Override
  public SingleResponse<Result> createIdentification(
      PostCustomerIdentificationRequest postCustomerIdentificationRequest) {
    return create.processAndLogCommand(
        new CreateCustomerIdentificationCommand(postCustomerIdentificationRequest));
  }

  @Override
  public SingleResponse<Result> delete(Long id) {
    return delete.processAndLogCommand(
        new DeleteCustomerIdentificationCommand(id));
  }
}
