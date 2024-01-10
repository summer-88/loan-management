package com.lipalater.loan.api.customer;


import com.lipalater.loan.dto.customer.info.CustomerDTO;
import com.lipalater.loan.dto.customer.info.CustomerDetailDTO;
import com.lipalater.loan.dto.customer.info.CustomerListQry;
import com.lipalater.loan.dto.customer.info.PostCustomerRequest;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface CustomerService {

  SingleResponse<Result> createCustomer(PostCustomerRequest postCustomerRequest);

  SingleResponse<CustomerDetailDTO> findById(Long id);

  PageResponse<CustomerDTO> page(CustomerListQry customerListQry);
}
