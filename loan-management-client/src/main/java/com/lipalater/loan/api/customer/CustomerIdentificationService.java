package com.lipalater.loan.api.customer;

import com.lipalater.loan.dto.customer.identification.PostCustomerIdentificationRequest;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface CustomerIdentificationService {

  SingleResponse<Result> createIdentification(
      PostCustomerIdentificationRequest postCustomerIdentificationRequest);

  SingleResponse<Result> delete(Long id);
}
