package com.lipalater.loan.web;


import com.lipalater.loan.api.CustomerService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.CustomerAddCmd;
import com.lipalater.loan.dto.CustomerListByNameQry;
import com.lipalater.loan.dto.data.CustomerDTO;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.Response;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequestMapping(value = "/customer")
@RequiredArgsConstructor
@RestController
@ApiVersion("1")
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping(value = "/hello/world")
    public String helloWorld() {
        return "Hello, welcome to COLA world!";
    }

    @GetMapping(value = "/{id}")
    public SingleResponse<CustomerDTO> detail(@PathVariable("id") Integer id){
        return customerService.detail(id);
    }

    @GetMapping(value = "/customer/{id}")
    public MultiResponse<CustomerDTO> listCustomerByName(@PathVariable("id") String name){
        CustomerListByNameQry customerListByNameQry = new CustomerListByNameQry();
        customerListByNameQry.setName(name);
        return customerService.listByName(customerListByNameQry);
    }

    @PostMapping(value = "/customer")
    public Response addCustomer(@RequestBody CustomerAddCmd customerAddCmd){
        return customerService.addCustomer(customerAddCmd);
    }
}
