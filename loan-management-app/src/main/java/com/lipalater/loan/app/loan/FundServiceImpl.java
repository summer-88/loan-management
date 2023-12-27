package com.lipalater.loan.app.loan;

import com.lipalater.loan.api.loan.FundService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.loan.command.CreateFundCommand;
import com.lipalater.loan.app.loan.command.FundUpdateCommand;
import com.lipalater.loan.app.loan.executor.FundUpdateCmdExe;
import com.lipalater.loan.app.loan.executor.query.FundQueryExecutor;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.fund.FundDto;
import com.lipalater.loan.dto.loan.fund.PostFundRequest;
import com.lipalater.loan.dto.loan.fund.PutFundRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.loan.mapper.FundMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FundServiceImpl implements FundService {

  private final FundQueryExecutor fundQueryExecutor;

  private final SynchronousCommandProcessingService<CreateFundCommand, Result> synchronousCommandProcessingService;

  private final FundUpdateCmdExe fundUpdateCmdExe;

  private final FundMapper fundMapper;

  @Override
  public MultiResponse<FundDto> retrieveFunds() {
    return MultiResponse.of(fundQueryExecutor.list().stream().map(fundMapper::toDto).toList());
  }

  @Override
  public SingleResponse<FundDto> retrieveFund(Long fundId) {
    return SingleResponse.of(fundMapper.toDto(fundQueryExecutor.find(fundId)));
  }

  @Override
  public SingleResponse<Result> createFund(PostFundRequest postFundRequest) {
    return synchronousCommandProcessingService.processAndLogCommand(
        new CreateFundCommand(postFundRequest));
  }

  @Override
  public SingleResponse<Result> updateFund(Long fundId, PutFundRequest putFundRequest) {
    return fundUpdateCmdExe.execute(new FundUpdateCommand(fundId, putFundRequest));
  }
}
