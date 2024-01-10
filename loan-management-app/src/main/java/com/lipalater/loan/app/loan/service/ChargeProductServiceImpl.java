package com.lipalater.loan.app.loan.service;

import com.lipalater.loan.api.loan.ChargeProductService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.product.charge.command.CreateChargeProductCommand;
import com.lipalater.loan.app.product.charge.command.DeleteChargeProductCommand;
import com.lipalater.loan.app.product.charge.command.UpdateChargeProductCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.product.repository.LoanChargeProductRepository;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.charge.ChargeProductDto;
import com.lipalater.loan.dto.loan.charge.PostChargeProductRequest;
import com.lipalater.loan.dto.loan.charge.PutChargeProductRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.loan.mapper.ChargeProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ChargeProductServiceImpl implements ChargeProductService {

  private final SynchronousCommandProcessingService<CreateChargeProductCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdateChargeProductCommand, Result> update;

  private final SynchronousCommandProcessingService<DeleteChargeProductCommand, Result> delete;


  private final ChargeProductMapper chargeProductMapper;

  private final LoanChargeProductRepository loanChargeProductRepository;

  @Override
  public SingleResponse<ChargeProductDto> retrieveCharge(Long chargeId) {
    return loanChargeProductRepository.find(chargeId)
        .map(chargeProductMapper::domainToDto)
        .map(SingleResponse::of)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CHARGE_PRODUCT, chargeId));
  }

  @Override
  public MultiResponse<ChargeProductDto> retrieveAllCharges() {
    return MultiResponse.of(
        chargeProductMapper.domainToDtoList(loanChargeProductRepository.findAll()));
  }

  @Override
  public SingleResponse<Result> createCharge(PostChargeProductRequest postChargeProductRequest) {
    CreateChargeProductCommand createChargeProductCommand = new CreateChargeProductCommand(
        postChargeProductRequest);
    return create.processAndLogCommand(createChargeProductCommand);
  }

  @Override
  public SingleResponse<Result> updateCharge(Long chargeId,
      PutChargeProductRequest putChargeProductRequest) {
    UpdateChargeProductCommand updateChargeProductCommand = new UpdateChargeProductCommand(chargeId,
        putChargeProductRequest);
    return update.processAndLogCommand(updateChargeProductCommand);
  }

  @Override
  public SingleResponse<Result> deleteCharge(Long chargeId) {
    DeleteChargeProductCommand deleteChargeProductCommand = new DeleteChargeProductCommand(
        chargeId);
    return delete.processAndLogCommand(deleteChargeProductCommand);
  }
}
