
package com.lipalater.loan.app.customer.executor;


import com.lipalater.loan.dto.CustomerAddCmd;
import com.lipalater.loan.dto.shared.Response;
import org.springframework.stereotype.Component;


@Component
public class CustomerAddCmdExe{

    public Response execute(CustomerAddCmd cmd) {

        return Response.buildSuccess();
    }

}
