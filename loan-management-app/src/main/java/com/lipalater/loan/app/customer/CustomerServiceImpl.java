package com.lipalater.loan.app.customer;


import com.lipalater.loan.app.customer.executor.CustomerAddCmdExe;
import com.lipalater.loan.app.customer.executor.query.CustomerListByNameQryExe;
import com.lipalater.loan.api.CustomerService;
import com.lipalater.loan.dto.CustomerAddCmd;
import com.lipalater.loan.dto.CustomerListByNameQry;
import com.lipalater.loan.dto.data.CustomerDTO;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.Response;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;



@Service
public class CustomerServiceImpl implements CustomerService {

    @Resource
    private CustomerAddCmdExe customerAddCmdExe;

    @Resource
    private CustomerListByNameQryExe customerListByNameQryExe;

    public Response addCustomer(CustomerAddCmd customerAddCmd) {
        return customerAddCmdExe.execute(customerAddCmd);
    }

    @Override
    public MultiResponse<CustomerDTO> listByName(CustomerListByNameQry customerListByNameQry) {
        return customerListByNameQryExe.execute(customerListByNameQry);
    }

}