package com.lipalater.loan.app.organisation;

import com.lipalater.loan.api.loan.PaymentTypeService;
import com.lipalater.loan.app.organisation.executor.PaymentTypeDeleteCmdExe;
import com.lipalater.loan.app.organisation.executor.PaymentTypeSaveCmdExe;
import com.lipalater.loan.app.organisation.executor.query.PaymentTypeQueryExecutor;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.paymenttype.PaymentTypeDTO;
import com.lipalater.loan.dto.loan.paymenttype.PaymentTypeSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.PaymentTypeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class PaymentTypeServiceImpl implements PaymentTypeService {

  private final PaymentTypeSaveCmdExe paymentTypeSaveCmdExe;

  private final PaymentTypeQueryExecutor paymentTypeQueryExecutor;

  private final PaymentTypeDeleteCmdExe paymentTypeDeleteCmdExe;

  private final PaymentTypeMapper paymentTypeMapper;

  @Override
  public SingleResponse<Result> savePaymentType(PaymentTypeSaveCmd paymentTypeSaveCmd) {
    return SingleResponse.of(Result.builder()
        .resourceId(paymentTypeSaveCmdExe.execute(paymentTypeSaveCmd).getId())
        .build());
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
    return SingleResponse.of(
        Result.builder().resourceId(paymentTypeDeleteCmdExe.execute(id)).build());
  }
}
