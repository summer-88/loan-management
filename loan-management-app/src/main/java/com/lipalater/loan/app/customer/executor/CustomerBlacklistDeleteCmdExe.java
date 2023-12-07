package com.lipalater.loan.app.customer.executor;

import com.lipalater.loan.domain.customer.repository.CustomerBlacklistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomerBlacklistDeleteCmdExe {

  private final CustomerBlacklistRepository customerBlacklistRepository;

  public Long execute(Long id) {
    return customerBlacklistRepository.delete(id);
  }
}
