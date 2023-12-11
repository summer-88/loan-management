package com.lipalater.loan.web.customer;


import com.alibaba.excel.EasyExcel;
import com.lipalater.loan.api.customer.CustomerService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.customer.info.CustomerAddCmd;
import com.lipalater.loan.dto.customer.info.CustomerDTO;
import com.lipalater.loan.dto.customer.info.CustomerDetailDTO;
import com.lipalater.loan.dto.customer.info.CustomerListQry;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
@Slf4j
public class CustomerController {

  private final CustomerService customerService;

  @PostMapping(value = "")
  @Operation(summary = "saveCustomer")
  public SingleResponse<Result> saveCustomer(
      @RequestBody @Validated CustomerAddCmd customerAddCmd) {
    return customerService.saveCustomer(customerAddCmd);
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
      CustomerListQry customerListQry) throws IOException {
//    ExcelUtil.exportExcel(response, "用户信息", CustomerDTO.class,
//        customerListQry, params -> customerService.page(customerListQry));
//    System.out.println();

    response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    response.setCharacterEncoding("utf-8");
    // 这里URLEncoder.encode可以防止中文乱码 当然和easyexcel没有关系
    String fileName = URLEncoder.encode("测试", "UTF-8").replaceAll("\\+", "%20");
    response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
    response.setHeader("Access-Control-Expose-Headers", "Content-Disposition");
    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
    EasyExcel.write(byteArrayOutputStream, CustomerDTO.class).sheet("模板").doWrite(customerService.page(customerListQry).getData());
    byte[] bytes = byteArrayOutputStream.toByteArray();
    log.info("contentLength:" + bytes.length);
    response.setContentLength(bytes.length);
    response.getOutputStream().write(bytes);
    response.getOutputStream().flush();
    response.getOutputStream().close();
  }
}
