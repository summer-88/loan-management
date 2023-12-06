package com.lipalater.loan.app.loan;

import com.lipalater.loan.api.loan.FundService;
import com.lipalater.loan.app.loan.command.FundCreateCommand;
import com.lipalater.loan.app.loan.command.FundUpdateCommand;
import com.lipalater.loan.app.loan.executor.FundCreateCmdExe;
import com.lipalater.loan.app.loan.executor.FundUpdateCmdExe;
import com.lipalater.loan.app.loan.executor.query.FundQueryExecutor;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.FundDTO;
import com.lipalater.loan.dto.loan.product.PostFundRequest;
import com.lipalater.loan.dto.loan.product.PutFundRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.loan.mapper.FundMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FundServiceImpl implements FundService {

  private final FundQueryExecutor fundQueryExecutor;

  private final FundCreateCmdExe fundCreateCmdExe;

  private final FundUpdateCmdExe fundUpdateCmdExe;

  private final FundMapper fundMapper;

  @Override
  public MultiResponse<FundDTO> retrieveFunds() {
    return MultiResponse.of(fundQueryExecutor.list().stream().map(fundMapper::toDto).toList());
  }

  @Override
  public SingleResponse<FundDTO> retrieveFund(Long fundId) {
    return SingleResponse.of(fundMapper.toDto(fundQueryExecutor.find(fundId)));
  }

  @Override
  public SingleResponse<Result> createFund(PostFundRequest postFundRequest) {
    return fundCreateCmdExe.execute(new FundCreateCommand(postFundRequest));
  }

  @Override
  public SingleResponse<Result> updateFund(Long fundId, PutFundRequest putFundRequest) {
    return fundUpdateCmdExe.execute(new FundUpdateCommand(fundId, putFundRequest));
  }
}
