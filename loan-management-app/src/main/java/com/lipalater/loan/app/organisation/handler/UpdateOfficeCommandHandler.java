package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.UpdateOfficeCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.office.PutOfficeRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.OfficeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.OFFICE, action = ActionName.UPDATE)
public class UpdateOfficeCommandHandler implements
    CommandSourceHandler<UpdateOfficeCommand, Result> {

  private final OfficeRepository officeRepository;

  private final OfficeMapper officeMapper;

  @Override
  public SingleResponse<Result> processCommand(UpdateOfficeCommand command) {
    PutOfficeRequest putOfficeRequest = command.getPutOfficeRequest();
    Office office = officeRepository.findByNameIgnoreCase(putOfficeRequest.getName());
    Office exist = officeRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.OFFICE, command.getId()));
    Assert.isTrue(office == null || office.getId().equals(exist.getId()),
        "Office already exists");

    Office domain = officeMapper.putRequestToDomain(putOfficeRequest);
    domain.setId(command.getId());
    return SingleResponse.of(
        Result.builder().resourceId(officeRepository.save(domain).getId()).build());
  }
}
