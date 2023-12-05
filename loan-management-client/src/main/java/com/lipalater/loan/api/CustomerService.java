package com.lipalater.loan.api;


import com.lipalater.loan.dto.customer.info.CustomerListQry;
import com.lipalater.loan.dto.customer.info.CustomerSaveCmd;
import com.lipalater.loan.dto.data.CustomerDTO;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface CustomerService {

  SingleResponse<Result> saveCustomer(CustomerSaveCmd customerSaveCmd);

  SingleResponse<CustomerDTO> findById(Long id);

  PageResponse<CustomerDTO> page(CustomerListQry customerListQry);
}
