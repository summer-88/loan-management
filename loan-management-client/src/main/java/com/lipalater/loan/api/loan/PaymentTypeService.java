package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.paymenttype.PaymentTypeDTO;
import com.lipalater.loan.dto.loan.paymenttype.PaymentTypeSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface PaymentTypeService {

  SingleResponse<Result> savePaymentType(PaymentTypeSaveCmd paymentTypeSaveCmd);

  SingleResponse<PaymentTypeDTO> findById(Long id);

  MultiResponse<PaymentTypeDTO> list();

  SingleResponse<Result> delete(Long id);
}
