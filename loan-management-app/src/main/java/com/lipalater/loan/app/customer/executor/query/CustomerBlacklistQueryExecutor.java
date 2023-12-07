package com.lipalater.loan.app.customer.executor.query;

import com.lipalater.loan.domain.customer.handler.CustomerBlacklistQueryHandler;
import com.lipalater.loan.domain.customer.model.CustomerBlacklist;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerBlacklistQueryExecutor {

  private final CustomerBlacklistQueryHandler customerBlacklistQueryHandler;

  public CustomerBlacklist execute(Long id) {
    return customerBlacklistQueryHandler.getById(id);
  }

  public PageResponse<CustomerBlacklist> page(PageQuery pageQuery) {
    return customerBlacklistQueryHandler.findAll(pageQuery);
  }
}
