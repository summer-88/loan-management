package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.domain.organisation.repository.PaymentTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class PaymentTypeDeleteCmdExe {

  private final PaymentTypeRepository paymentTypeRepository;

  public Long execute(Long id) {
    return paymentTypeRepository.delete(id);
  }
}
