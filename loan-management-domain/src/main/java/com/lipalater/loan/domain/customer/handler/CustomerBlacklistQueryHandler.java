package com.lipalater.loan.domain.customer.handler;

import com.lipalater.loan.domain.customer.model.CustomerBlacklist;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;

public interface CustomerBlacklistQueryHandler {

  CustomerBlacklist getById(Long id);

  PageResponse<CustomerBlacklist> findAll(PageQuery pageQuery);
}
