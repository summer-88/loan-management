package com.lipalater.loan.app.organisation.handler;


import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.CreateOfficeCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.office.PostOfficeRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.OFFICE, action = ActionName.CREATE)
public class CreateOfficeCommandHandler implements
    CommandSourceHandler<CreateOfficeCommand, Result> {

  private final OfficeRepository officeRepository;

  @Override
  public SingleResponse<Result> processCommand(CreateOfficeCommand command) {
    PostOfficeRequest postOfficeRequest = command.getPostOfficeRequest();
    Office byNameIgnoreCase = officeRepository.findByNameIgnoreCase(postOfficeRequest.getName());
    Assert.isTrue(byNameIgnoreCase == null, "Office already exists");
    Office parent = officeRepository.find(postOfficeRequest.getParentId())
        .orElseThrow(
            () -> ExceptionFactory.notFound(EntityName.OFFICE, postOfficeRequest.getParentId()));
    Office office = Office.create(parent, postOfficeRequest.getName(),
        postOfficeRequest.getOpeningDate());
    return SingleResponse.of(Result.builder().resourceId(
            officeRepository.save(office).getId())
        .build());
  }
}
