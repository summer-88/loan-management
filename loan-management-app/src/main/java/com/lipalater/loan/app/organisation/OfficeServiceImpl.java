package com.lipalater.loan.app.organisation;

import com.lipalater.loan.api.OfficeService;
import com.lipalater.loan.app.organisation.executor.OfficeSaveCmdExe;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.office.OfficeSaveCmd;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class OfficeServiceImpl implements OfficeService {

  private final OfficeRepository officeRepository;

  private final OfficeSaveCmdExe officeSaveCmdExe;

  @Override
  public SingleResponse<Result> saveOffice(OfficeSaveCmd officeSaveCmd) {
    return SingleResponse.of(Result.builder()
        .resourceId(officeRepository.save(officeSaveCmdExe.execute(officeSaveCmd)).getId())
        .build());
  }
}
