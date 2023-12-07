package com.lipalater.loan.domain.customer.handler.impl;

import com.lipalater.loan.domain.customer.handler.CustomerBlacklistQueryHandler;
import com.lipalater.loan.domain.customer.model.CustomerBlacklist;
import com.lipalater.loan.domain.customer.repository.CustomerBlacklistRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomerBlacklistQueryHandlerImpl implements CustomerBlacklistQueryHandler {

  private final CustomerBlacklistRepository customerBlacklistRepository;

  @Override
  public CustomerBlacklist getById(Long id) {
    return customerBlacklistRepository.find(id).orElse(null);
  }

  @Override
  public PageResponse<CustomerBlacklist> findAll(PageQuery pageQuery) {
    return customerBlacklistRepository.findAll(pageQuery);
  }
}
