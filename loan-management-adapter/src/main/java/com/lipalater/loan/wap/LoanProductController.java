package com.lipalater.loan.wap;

import com.lipalater.loan.api.version.ApiVersion;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(value = "/loan/product")
@RequiredArgsConstructor
@RestController
@ApiVersion("1")
public class LoanProductController {

//    @PostMapping(value = "/add")
//    public Response addProduct(@RequestBody CustomerAddCmd customerAddCmd){
//        return customerService.addCustomer(customerAddCmd);
//    }
}
