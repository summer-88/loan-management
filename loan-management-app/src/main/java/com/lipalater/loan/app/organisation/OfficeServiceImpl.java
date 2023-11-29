package com.lipalater.loan.app.organisation;

import com.lipalater.loan.api.organization.OfficeService;
import com.lipalater.loan.app.organisation.executor.OfficeSaveCmdExe;
import com.lipalater.loan.app.organisation.executor.query.OfficeQueryExecutor;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.office.OfficeDTO;
import com.lipalater.loan.dto.organization.office.OfficeListQry;
import com.lipalater.loan.dto.organization.office.OfficeSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.organisation.mapper.OfficeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class OfficeServiceImpl implements OfficeService {

  private final OfficeSaveCmdExe officeSaveCmdExe;

  private final OfficeQueryExecutor officeQueryExecutor;

  private final OfficeMapper officeMapper;

  @Override
  public SingleResponse<Result> saveOffice(OfficeSaveCmd officeSaveCmd) {
    return SingleResponse.of(Result.builder()
        .resourceId(officeSaveCmdExe.execute(officeSaveCmd).getId())
        .build());
  }

  @Override
  public SingleResponse<OfficeDTO> findOfficeById(Integer id) {
    return SingleResponse.of(officeMapper.toDTO(officeQueryExecutor.execute(id)));
  }

  @Override
  public PageResponse<OfficeDTO> page(OfficeListQry officeListQry) {
    PageResponse<Office> pageResponse = officeQueryExecutor.page(officeListQry);
    return PageResponse.of(officeMapper.toDTOList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }

  @Override
  public MultiResponse<OfficeDTO> list() {
    return MultiResponse.of(officeMapper.toDTOList(officeQueryExecutor.list()));
  }
}
