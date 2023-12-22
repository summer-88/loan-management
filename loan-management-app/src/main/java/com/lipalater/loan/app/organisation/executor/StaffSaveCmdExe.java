package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.domain.organisation.repository.StaffRepository;
import com.lipalater.loan.dto.organization.staff.StaffSaveCmd;
import com.lipalater.loan.infrastructure.organisation.mapper.StaffMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class StaffSaveCmdExe {

  private final StaffRepository staffRepository;

  private final StaffMapper staffMapper;

  public Staff execute(StaffSaveCmd staffSaveCmd) {
    Staff staff = staffRepository.findByOfficeIdAndFirstNameIgnoreCaseAndLastNameIgnoreCase(
        staffSaveCmd.getOfficeId(), staffSaveCmd.getFirstName(), staffSaveCmd.getLastName());

    if (staffSaveCmd.getId() == null) {
      Assert.isTrue(staff == null, "Staff already exists");
    } else {
      Staff exist = staffRepository.find(staffSaveCmd.getId())
          .orElseThrow(() -> new NotFoundException("id not found"));
      Assert.isTrue(staff == null || staff.getId().equals(exist.getId()),
          "Staff already exists");
    }

    return staffRepository.save(staffMapper.cmdToDomain(staffSaveCmd));
  }
}
