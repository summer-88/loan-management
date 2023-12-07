package com.lipalater.loan.domain.customer.repository;

import com.lipalater.loan.domain.customer.enums.IdentifierType;
import com.lipalater.loan.domain.customer.model.CustomerBlacklist;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;

public interface CustomerBlacklistRepository extends BaseRepository<CustomerBlacklist, Long> {

  CustomerBlacklist findByIdentifierTypeAndDocumentKeyIgnoreCase(IdentifierType identifierType,
      String documentKey);

  PageResponse<CustomerBlacklist> findAll(PageQuery pageQuery);
}
