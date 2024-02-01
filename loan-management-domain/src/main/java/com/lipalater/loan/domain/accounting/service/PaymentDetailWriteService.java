package com.lipalater.loan.domain.accounting.service;

import com.lipalater.loan.domain.accounting.model.PaymentDetail;

public interface PaymentDetailWriteService {

  PaymentDetail createPaymentDetail(Long paymentTypeId, String accountNumber,
      String checkNumber, String routingCode, String receiptNumber, String bankNumber);

}
