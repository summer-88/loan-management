package com.lipalater.loan.app.organisation.service;

import com.lipalater.loan.api.loan.PaymentTypeService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.organisation.command.CreatePaymentTypeCommand;
import com.lipalater.loan.app.organisation.command.DeletePaymentTypeCommand;
import com.lipalater.loan.app.organisation.command.UpdatePaymentTypeCommand;
import com.lipalater.loan.app.organisation.executor.PaymentTypeQueryExecutor;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.paymenttype.PaymentTypeDTO;
import com.lipalater.loan.dto.loan.paymenttype.PostPaymentTypeRequest;
import com.lipalater.loan.dto.loan.paymenttype.PutPaymentTypeRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.PaymentTypeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class PaymentTypeServiceImpl implements PaymentTypeService {

  private final SynchronousCommandProcessingService<CreatePaymentTypeCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdatePaymentTypeCommand, Result> update;

  private final SynchronousCommandProcessingService<DeletePaymentTypeCommand, Result> delete;

  private final PaymentTypeQueryExecutor paymentTypeQueryExecutor;

  private final PaymentTypeMapper paymentTypeMapper;

  @Override
  public SingleResponse<Result> createPaymentType(PostPaymentTypeRequest postPaymentTypeRequest) {
    return create.processAndLogCommand(
        new CreatePaymentTypeCommand(postPaymentTypeRequest));
  }

  @Override
  public SingleResponse<Result> updatePaymentType(Long id,
      PutPaymentTypeRequest putPaymentTypeRequest) {
    return update.processAndLogCommand(
        new UpdatePaymentTypeCommand(id, putPaymentTypeRequest));
  }

  @Override
  public SingleResponse<PaymentTypeDTO> findById(Long id) {
    return SingleResponse.of(paymentTypeMapper.toDTO(paymentTypeQueryExecutor.execute(id)));
  }

  @Override
  public MultiResponse<PaymentTypeDTO> list() {
    return MultiResponse.of(paymentTypeMapper.toDTOList(paymentTypeQueryExecutor.list()));
  }

  @Override
  public SingleResponse<Result> delete(Long id) {
    return delete.processAndLogCommand(new DeletePaymentTypeCommand(id));
  }
}
