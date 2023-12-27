package com.lipalater.loan.app.loan;

import com.lipalater.loan.api.loan.ChargeProductService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.loan.command.LoanChargeProductCreateCommand;
import com.lipalater.loan.app.loan.mapper.LoanChargeProductMapper;
import com.lipalater.loan.domain.loan.repository.LoanChargeProductRepository;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.charge.ChargeProductDto;
import com.lipalater.loan.dto.loan.charge.PostChargeProductRequest;
import com.lipalater.loan.dto.loan.charge.PutChargeProductRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ChargeProductServiceImpl implements ChargeProductService {

  private final SynchronousCommandProcessingService<LoanChargeProductCreateCommand,Result> synchronousCommandProcessingService;

  private final LoanChargeProductMapper loanChargeProductMapper;

  private final LoanChargeProductRepository loanChargeProductRepository;

  @Override
  public SingleResponse<ChargeProductDto> retrieveCharge(Long chargeId) {
    return loanChargeProductRepository.find(chargeId)
        .map(loanChargeProductMapper::domainToDto)
        .map(SingleResponse::of)
        .orElseThrow();
  }

  @Override
  public MultiResponse<ChargeProductDto> retrieveAllCharges() {
    return null;
  }

  @Override
  public SingleResponse<Result> createCharge(PostChargeProductRequest postChargeProductRequest) {
    LoanChargeProductCreateCommand loanChargeProductCreateCommand = loanChargeProductMapper.postRequestToCommand(
        postChargeProductRequest);
    return synchronousCommandProcessingService.processAndLogCommand(loanChargeProductCreateCommand);
  }

  @Override
  public SingleResponse<Result> updateCharge(Long chargeId,
      PutChargeProductRequest putChargeProductRequest) {
    return null;
  }

  @Override
  public SingleResponse<Result> deleteCharge(Long chargeId) {
    return null;
  }
}
