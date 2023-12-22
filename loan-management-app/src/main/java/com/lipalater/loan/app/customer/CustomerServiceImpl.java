package com.lipalater.loan.app.customer;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.api.customer.CustomerService;
import com.lipalater.loan.app.customer.executor.CustomerSaveCmdExe;
import com.lipalater.loan.app.customer.executor.query.CustomerQueryExecutor;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.dto.customer.info.CustomerDTO;
import com.lipalater.loan.dto.customer.info.CustomerDetailDTO;
import com.lipalater.loan.dto.customer.info.CustomerListQry;
import com.lipalater.loan.dto.customer.info.CustomerSaveCmd;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.customer.mapper.CustomerMapper;
import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomerServiceImpl implements CustomerService {

  private final CustomerSaveCmdExe customerSaveCmdExe;
  private final CustomerQueryExecutor customerQueryExecutor;
  private final CustomerMapper customerMapper;

  @Override
  public SingleResponse<Result> saveCustomer(CustomerSaveCmd customerSaveCmd) {
    return SingleResponse.of(
        Result.builder().resourceId(customerSaveCmdExe.execute(customerSaveCmd).getId()).build());
  }

  @Override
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
  public PageResponse<CustomerDTO> page(CustomerListQry customerListQry) {
    PageResponse<Customer> pageResponse = customerQueryExecutor.page(customerListQry);

    return PageResponse.of(customerMapper.toDTOList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }
}