package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.organization.office.OfficeSaveCmd;
import com.lipalater.loan.infrastructure.organisation.mapper.OfficeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class OfficeSaveCmdExe {

  private final OfficeRepository officeRepository;

  private final OfficeMapper officeMapper;

  public Office execute(OfficeSaveCmd officeSaveCmd) {
    Office office = officeRepository.findByNameIgnoreCase(officeSaveCmd.getName());

    if (officeSaveCmd.getId() == null) {
      Assert.isTrue(office == null, "Office already exists");
    } else {
      Office exist = officeRepository.find(officeSaveCmd.getId())
          .orElseThrow(() -> new NotFoundException("id not found"));
      Assert.isTrue(office == null || office.getId().equals(exist.getId()),
          "Office already exists");
    }

    return officeRepository.save(officeMapper.cmdToDomain(officeSaveCmd));
  }
}
