package com.lipalater.loan.app.organisation.service;

import com.lipalater.loan.api.organization.OfficeService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.organisation.command.CreateOfficeCommand;
import com.lipalater.loan.app.organisation.command.UpdateOfficeCommand;
import com.lipalater.loan.app.organisation.executor.OfficeQueryExecutor;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.office.OfficeDTO;
import com.lipalater.loan.dto.organization.office.OfficeListQry;
import com.lipalater.loan.dto.organization.office.PostOfficeRequest;
import com.lipalater.loan.dto.organization.office.PutOfficeRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.OfficeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class OfficeServiceImpl implements OfficeService {

  private final SynchronousCommandProcessingService<CreateOfficeCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdateOfficeCommand, Result> update;

  private final OfficeQueryExecutor officeQueryExecutor;

  private final OfficeMapper officeMapper;

  @Transactional
  @Override
  public SingleResponse<Result> createOffice(PostOfficeRequest postOfficeRequest) {
    return create.processAndLogCommand(
        new CreateOfficeCommand(postOfficeRequest));
  }

  @Transactional
  @Override
  public SingleResponse<Result> updateOffice(Long id, PutOfficeRequest putOfficeRequest) {
    return update.processAndLogCommand(
        new UpdateOfficeCommand(id, putOfficeRequest));
  }

  @Transactional
  @Override
  public SingleResponse<OfficeDTO> findOfficeById(Long id) {
    return SingleResponse.of(officeMapper.toDTO(officeQueryExecutor.execute(id)));
  }

  @Transactional
  @Override
  public PageResponse<OfficeDTO> page(OfficeListQry officeListQry) {
    PageResponse<Office> pageResponse = officeQueryExecutor.page(officeListQry);
    return PageResponse.of(officeMapper.toDTOList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }

  @Transactional
  @Override
  public MultiResponse<OfficeDTO> list() {
    return MultiResponse.of(officeMapper.toDTOList(officeQueryExecutor.list()));
  }
}
