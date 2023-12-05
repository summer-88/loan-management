package com.lipalater.loan.domain.organisation.handler.impl;

import com.lipalater.loan.domain.organisation.handler.StaffQueryHandler;
import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.domain.organisation.repository.StaffRepository;
import com.lipalater.loan.dto.organization.staff.StaffListQry;
import com.lipalater.loan.dto.organization.staff.StaffOfficeListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class StaffQueryHandlerImpl implements StaffQueryHandler {

  private final StaffRepository staffRepository;

  @Override
  public Staff findById(Long id) {
    return staffRepository.find(id).orElse(null);
  }

  @Override
  public PageResponse<Staff> findAll(StaffListQry staffListQry) {
    return staffRepository.findAll(staffListQry);
  }

  @Override
  public List<Staff> findByOffice(StaffOfficeListQry staffOfficeListQry) {
    return staffRepository.findByOffice(staffOfficeListQry);
  }
}
