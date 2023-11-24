package com.lipalater.loan.app.customer.executor.query;

import com.lipalater.loan.dto.CustomerListByNameQry;
import com.lipalater.loan.dto.data.CustomerDTO;
import com.lipalater.loan.dto.shared.MultiResponse;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;


@Component
public class CustomerListQueryExecutor {

  public MultiResponse<CustomerDTO> execute(CustomerListByNameQry cmd) {
    List<CustomerDTO> customerDTOList = new ArrayList<>();
    CustomerDTO customerDTO = new CustomerDTO();
    customerDTOList.add(customerDTO);
    return MultiResponse.of(customerDTOList);
  }
}
