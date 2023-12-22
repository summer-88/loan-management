package com.lipalater.loan.app.customer;

import com.lipalater.loan.api.customer.CustomerBlacklistService;
import com.lipalater.loan.app.customer.executor.CustomerBlacklistDeleteCmdExe;
import com.lipalater.loan.app.customer.executor.CustomerBlacklistSaveCmdExe;
import com.lipalater.loan.app.customer.executor.query.CustomerBlacklistQueryExecutor;
import com.lipalater.loan.domain.customer.model.CustomerBlacklist;
import com.lipalater.loan.dto.customer.blacklist.CustomerBlacklistDTO;
import com.lipalater.loan.dto.customer.blacklist.CustomerBlacklistSaveCmd;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.customer.mapper.CustomerBlacklistMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomerBlacklistServiceImpl implements CustomerBlacklistService {

  private final CustomerBlacklistSaveCmdExe customerBlacklistSaveCmdExe;

  private final CustomerBlacklistMapper customerBlacklistMapper;

  private final CustomerBlacklistQueryExecutor customerBlacklistQueryExecutor;

  private final CustomerBlacklistDeleteCmdExe customerBlacklistDeleteCmdExe;

  @Override
  public SingleResponse<Result> saveBlacklist(CustomerBlacklistSaveCmd customerBlacklistSaveCmd) {
    return SingleResponse.of(
        Result.builder()
            .resourceId(customerBlacklistSaveCmdExe.execute(customerBlacklistSaveCmd).getId())
            .build());
  }

  @Override
  public SingleResponse<CustomerBlacklistDTO> findBlacklistById(Long id) {
    return SingleResponse.of(
        customerBlacklistMapper.toDTO(customerBlacklistQueryExecutor.execute(id)));
  }

  @Override
  public PageResponse<CustomerBlacklistDTO> page(PageQuery pageQuery) {
    PageResponse<CustomerBlacklist> pageResponse = customerBlacklistQueryExecutor.page(pageQuery);
    return PageResponse.of(customerBlacklistMapper.toDTOList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }

  @Override
  public SingleResponse<Result> delete(Long id) {
    return SingleResponse.of(
        Result.builder().resourceId(customerBlacklistDeleteCmdExe.execute(id)).build());
  }
}
