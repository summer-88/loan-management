
package com.lipalater.loan.app.customer.executor;


import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.dto.CustomerAddCmd;
import com.lipalater.loan.dto.data.ErrorCode;
import com.lipalater.loan.dto.shared.Response;
import org.springframework.stereotype.Component;


@Component
public class CustomerAddCmdExe{

    public Response execute(CustomerAddCmd cmd) {
        //The flow of usecase is defined here.
        //The core ablility should be implemented in Domain. or sink to Domian gradually
        if(cmd.getCustomerDTO().getCompanyName().equals("ConflictCompanyName")){
            throw new BizException(ErrorCode.B_CUSTOMER_COMPANY_NAME_CONFLICT.getErrCode(), "公司名冲突");
        }
        return Response.buildSuccess();
    }

}
