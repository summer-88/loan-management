package com.lipalater.loan.app.customer;

import com.lipalater.loan.api.customer.CustomerIdentificationService;
import com.lipalater.loan.app.customer.executor.CustomerIdentificationDeleteCmdExe;
import com.lipalater.loan.app.customer.executor.CustomerIdentificationSaveCmdExe;
import com.lipalater.loan.dto.customer.identification.CustomerIdentificationSaveCmd;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomerIdentificationServiceImpl implements CustomerIdentificationService {

  private final CustomerIdentificationSaveCmdExe customerIdentificationSaveCmdExe;

  private final CustomerIdentificationDeleteCmdExe customerIdentificationDeleteCmdExe;

  @Override
  public SingleResponse<Result> saveIdentification(
      CustomerIdentificationSaveCmd customerIdentificationSaveCmd) {
    return SingleResponse.of(
        Result.builder().resourceId(
                customerIdentificationSaveCmdExe.execute(customerIdentificationSaveCmd).getId())
            .build());
  }

  @Override
  public SingleResponse<Result> delete(Long id) {
    return SingleResponse.of(
        Result.builder().resourceId(customerIdentificationDeleteCmdExe.execute(id)).build());
  }
}
