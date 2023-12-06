package com.lipalater.loan.app.customer.executor;

import com.lipalater.loan.domain.customer.repository.CustomerIdentificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class CustomerIdentificationDeleteCmdExe {

  private final CustomerIdentificationRepository customerIdentificationRepository;

  public Long execute(Long id) {
    return customerIdentificationRepository.delete(id);
  }
}
