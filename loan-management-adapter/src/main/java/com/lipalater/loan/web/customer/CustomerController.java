package com.lipalater.loan.web.customer;


import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.customer.CustomerService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.customer.info.CustomerDTO;
import com.lipalater.loan.dto.customer.info.CustomerDetailDTO;
import com.lipalater.loan.dto.customer.info.CustomerListQry;
import com.lipalater.loan.dto.customer.info.PostCustomerRequest;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.util.excel.ExcelUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Tag(name = "Customers", description = "Customers are the people who take loans from the MFI. Customers are grouped into groups and groups are assigned to loan officers.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/customer")
public class CustomerController {

  private final CustomerService customerService;

  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  @Operation(summary = "createCustomer")
  public SingleResponse<Result> createCustomer(
      @RequestBody @Validated PostCustomerRequest postCustomerRequest) {
    return customerService.createCustomer(postCustomerRequest);
  }

  @GetMapping(value = "")
  @Operation(summary = "getCustomerPage")
  public PageResponse<CustomerDTO> getCustomerPage(CustomerListQry customerListQry) {
    return customerService.page(customerListQry);
  }

  @GetMapping(value = "/{id}")
  @Operation(summary = "getCustomerDetail")
  public SingleResponse<CustomerDetailDTO> getCustomerDetail(@PathVariable("id") Long id) {
    return customerService.findById(id);
  }

  @GetMapping(value = "/export")
  @Operation(summary = "exportCustomer")
  public void exportCustomer(HttpServletResponse response,
      CustomerListQry customerListQry) {
    ExcelUtil.exportExcel(response, "customer_info", CustomerDTO.class,
        customerListQry, params -> customerService.page(customerListQry));
  }
}
