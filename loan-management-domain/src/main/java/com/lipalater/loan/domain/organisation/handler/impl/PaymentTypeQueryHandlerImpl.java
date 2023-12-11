package com.lipalater.loan.domain.organisation.handler.impl;

import com.lipalater.loan.domain.organisation.handler.PaymentTypeQueryHandler;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.organisation.repository.PaymentTypeRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class PaymentTypeQueryHandlerImpl implements PaymentTypeQueryHandler {

  private final PaymentTypeRepository paymentTypeRepository;

  @Override
  public PaymentType findById(Long id) {
    return paymentTypeRepository.find(id).orElse(null);
  }

  @Override
  public List<PaymentType> findList() {
    return paymentTypeRepository.findList();
  }
}
