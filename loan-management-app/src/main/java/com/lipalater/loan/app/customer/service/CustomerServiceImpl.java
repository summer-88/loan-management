package com.lipalater.loan.app.customer.service;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.api.customer.CustomerService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.customer.command.CreateCustomerCommand;
import com.lipalater.loan.app.customer.executor.CustomerQueryExecutor;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.dto.customer.info.CustomerDTO;
import com.lipalater.loan.dto.customer.info.CustomerDetailDTO;
import com.lipalater.loan.dto.customer.info.CustomerListQry;
import com.lipalater.loan.dto.customer.info.PostCustomerRequest;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.customer.mapper.CustomerMapper;
import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class CustomerServiceImpl implements CustomerService {

  private final CustomerQueryExecutor customerQueryExecutor;
  private final CustomerMapper customerMapper;

  private final SynchronousCommandProcessingService<CreateCustomerCommand, Result> create;

  @Override
  @Transactional
  public SingleResponse<Result> createCustomer(PostCustomerRequest postCustomerRequest) {
    return create.processAndLogCommand(
        new CreateCustomerCommand(postCustomerRequest));
  }

  @Override
  @Transactional
  public SingleResponse<CustomerDetailDTO> findById(Long id) {
    CustomerDetailDTO customerDetailDTO = customerMapper.toDetail(
        customerQueryExecutor.execute(id));
    customerDetailDTO = Optional.ofNullable(customerDetailDTO)
        .orElseThrow(() -> new NotFoundException("Customer not found"));
    customerDetailDTO.getIdentifiers().forEach(i ->
        i.setIdentifierType(Arrays.asList(i.getIdentifierType().toLowerCase().split("_")).stream()
            .map(CharSequenceUtil::upperFirst).collect(Collectors.joining(" ")))
    );
    return SingleResponse.of(customerDetailDTO);
  }

  @Override
  @Transactional
  public PageResponse<CustomerDTO> page(CustomerListQry customerListQry) {
    PageResponse<Customer> pageResponse = customerQueryExecutor.page(customerListQry);

    return PageResponse.of(customerMapper.toDTOList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }
}