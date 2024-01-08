package com.lipalater.loan.app.loan.rate;

import com.lipalater.loan.api.loan.RateService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.loan.rate.command.CreateRateCommand;
import com.lipalater.loan.app.loan.rate.command.UpdateRateCommand;
import com.lipalater.loan.domain.loan.repository.RateRepository;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.rate.PostRateRequest;
import com.lipalater.loan.dto.loan.rate.PutRateRequest;
import com.lipalater.loan.dto.loan.rate.RateDto;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.loan.mapper.RateMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RateServiceImpl implements RateService {

  private final SynchronousCommandProcessingService<CreateRateCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdateRateCommand, Result> update;

  private final RateRepository rateRepository;

  private final RateMapper rateMapper;

  @Override
  public SingleResponse<RateDto> retrieveRate(Long rateId) {
    return SingleResponse.of(rateRepository.find(rateId).map(rateMapper::toDto).orElse(null));
  }

  @Override
  public MultiResponse<RateDto> retrieveRates() {
    return MultiResponse.of(rateMapper.toDtoList(rateRepository.findAll()));
  }

  @Override
  public SingleResponse<Result> createRate(PostRateRequest postRateRequest) {
    return create.processAndLogCommand(new CreateRateCommand(postRateRequest));
  }

  @Override
  public SingleResponse<Result> updateRate(Long rateId, PutRateRequest putRateRequest) {
    return update.processAndLogCommand(new UpdateRateCommand(rateId, putRateRequest));
  }
}
