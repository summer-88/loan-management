package com.lipalater.loan.domain.organisation.handler.impl;

import com.lipalater.loan.domain.organisation.handler.OfficeQueryHandler;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.organization.office.OfficeListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class OfficeQueryHandlerImpl implements OfficeQueryHandler {

  private final OfficeRepository officeRepository;

  @Override
  public Office findById(Integer id) {
    return officeRepository.find(id).orElse(null);
  }

  @Override
  public PageResponse<Office> findAll(OfficeListQry officeListQry) {
    return officeRepository.findAll(officeListQry);
  }

  @Override
  public List<Office> findList() {
    return officeRepository.findList();
  }
}
