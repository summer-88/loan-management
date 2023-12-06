package com.lipalater.loan.api.customer;

import com.lipalater.loan.dto.customer.identification.CustomerIdentificationSaveCmd;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface CustomerIdentificationService {

  SingleResponse<Result> saveIdentification(
      CustomerIdentificationSaveCmd customerIdentificationSaveCmd);

  SingleResponse<Result> delete(Long id);
}
