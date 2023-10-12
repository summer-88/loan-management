package com.lipalater.loan.api;


import com.lipalater.loan.dto.CustomerAddCmd;
import com.lipalater.loan.dto.CustomerListByNameQry;
import com.lipalater.loan.dto.data.CustomerDTO;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.Response;

public interface CustomerService {

    Response addCustomer(CustomerAddCmd customerAddCmd);

    MultiResponse<CustomerDTO> listByName(CustomerListByNameQry customerListByNameQry);
}
