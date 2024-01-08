package com.lipalater.loan.app.organisation.handler;


import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.CreateOfficeCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.office.PostOfficeRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.OfficeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.OFFICE, action = ActionName.CREATE)
public class CreateOfficeCommandHandler implements
    CommandSourceHandler<CreateOfficeCommand, Result> {

  private final OfficeRepository officeRepository;

  private final OfficeMapper officeMapper;

  @Override
  public SingleResponse<Result> processCommand(CreateOfficeCommand command) {
    PostOfficeRequest postOfficeRequest = command.getPostOfficeRequest();
    Office office = officeRepository.findByNameIgnoreCase(postOfficeRequest.getName());
    Assert.isTrue(office == null, "Office already exists");

    return SingleResponse.of(Result.builder().resourceId(
            officeRepository.save(officeMapper.postRequestToDomain(postOfficeRequest)).getId())
        .build());
  }
}
