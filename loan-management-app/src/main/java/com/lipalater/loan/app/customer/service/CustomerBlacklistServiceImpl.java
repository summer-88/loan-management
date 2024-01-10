package com.lipalater.loan.app.customer.service;

import com.lipalater.loan.api.customer.CustomerBlacklistService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.customer.command.CreateCustomerBlacklistCommand;
import com.lipalater.loan.app.customer.command.DeleteCustomerBlacklistCommand;
import com.lipalater.loan.app.customer.command.UpdateCustomerBlacklistCommand;
import com.lipalater.loan.app.customer.executor.CustomerBlacklistQueryExecutor;
import com.lipalater.loan.domain.customer.model.CustomerBlacklist;
import com.lipalater.loan.dto.customer.blacklist.CustomerBlacklistDTO;
import com.lipalater.loan.dto.customer.blacklist.PostCustomerBlacklistRequest;
import com.lipalater.loan.dto.customer.blacklist.PutCustomerBlacklistRequest;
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

  private final CustomerBlacklistMapper customerBlacklistMapper;

  private final CustomerBlacklistQueryExecutor customerBlacklistQueryExecutor;

  private final SynchronousCommandProcessingService<CreateCustomerBlacklistCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdateCustomerBlacklistCommand, Result> update;

  private final SynchronousCommandProcessingService<DeleteCustomerBlacklistCommand, Result> delete;

  @Override
  public SingleResponse<Result> createBlacklist(
      PostCustomerBlacklistRequest postCustomerBlacklistRequest) {
    return create.processAndLogCommand(
        new CreateCustomerBlacklistCommand(postCustomerBlacklistRequest));
  }

  @Override
  public SingleResponse<Result> updateBlacklist(Long id,
      PutCustomerBlacklistRequest putCustomerBlacklistRequest) {
    return update.processAndLogCommand(
        new UpdateCustomerBlacklistCommand(id, putCustomerBlacklistRequest));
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
    return delete.processAndLogCommand(
        new DeleteCustomerBlacklistCommand(id));
  }
}
