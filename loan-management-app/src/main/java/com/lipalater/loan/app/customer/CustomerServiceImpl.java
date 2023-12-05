package com.lipalater.loan.app.customer;


import com.lipalater.loan.api.CustomerService;
import com.lipalater.loan.app.customer.executor.CustomerSaveCmdExe;
import com.lipalater.loan.app.customer.executor.query.CustomerQueryExecutor;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.dto.customer.info.CustomerListQry;
import com.lipalater.loan.dto.customer.info.CustomerSaveCmd;
import com.lipalater.loan.dto.data.CustomerDTO;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.customer.mapper.CustomerMapper;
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
  public SingleResponse<CustomerDTO> findById(Long id) {
    return SingleResponse.of(customerMapper.toDTO(customerQueryExecutor.execute(id)));
  }

  @Override
  public PageResponse<CustomerDTO> page(CustomerListQry customerListQry) {
    PageResponse<Customer> pageResponse = customerQueryExecutor.page(customerListQry);

    return PageResponse.of(customerMapper.toDTOList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }
}