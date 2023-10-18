package com.lipalater.loan.app.customer;


import com.lipalater.loan.api.CustomerService;
import com.lipalater.loan.app.customer.executor.CustomerAddCmdExe;
import com.lipalater.loan.app.customer.executor.query.CustomerListQueryExecutor;
import com.lipalater.loan.app.customer.executor.query.CustomerQueryExecutor;
import com.lipalater.loan.dto.CustomerAddCmd;
import com.lipalater.loan.dto.CustomerListByNameQry;
import com.lipalater.loan.dto.data.CustomerDTO;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.Response;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@RequiredArgsConstructor
@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerAddCmdExe customerAddCmdExe;
    private final CustomerQueryExecutor customerQueryExecutor;
    private final CustomerListQueryExecutor customerListQueryExecutor;

    public Response addCustomer(CustomerAddCmd customerAddCmd) {
        return customerAddCmdExe.execute(customerAddCmd);
    }

    @Override
    public SingleResponse<CustomerDTO> detail(Integer id) {
        return customerQueryExecutor.execute(id);
    }

    @Override
    public MultiResponse<CustomerDTO> listByName(CustomerListByNameQry customerListByNameQry) {
        return customerListQueryExecutor.execute(customerListByNameQry);
    }

}