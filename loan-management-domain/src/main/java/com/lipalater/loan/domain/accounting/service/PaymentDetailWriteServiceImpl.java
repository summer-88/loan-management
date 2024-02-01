package com.lipalater.loan.domain.accounting.service;

import com.lipalater.loan.domain.accounting.model.PaymentDetail;
import com.lipalater.loan.domain.accounting.repository.PaymentDetailRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.organisation.repository.PaymentTypeRepository;
import com.lipalater.loan.dto.data.EntityName;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PaymentDetailWriteServiceImpl implements PaymentDetailWriteService {

  private final PaymentDetailRepository paymentDetailRepository;
  private final PaymentTypeRepository paymentTypeRepository;

  @Transactional
  @Override
  public PaymentDetail createPaymentDetail(Long paymentTypeId, String accountNumber,
      String checkNumber, String routingCode, String receiptNumber, String bankNumber) {
    PaymentType paymentType = paymentTypeRepository.find(paymentTypeId)
        .orElseThrow(() -> ExceptionFactory
            .notFound(EntityName.PAYMENT_TYPE, paymentTypeId));
    PaymentDetail paymentDetail = PaymentDetail.generatePaymentDetail(paymentType,
        accountNumber, checkNumber, routingCode, receiptNumber, bankNumber);
    return paymentDetailRepository.save(paymentDetail);
  }
}
