package com.lipalater.loan.web.customer;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.customer.CustomerBlacklistService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.customer.blacklist.CustomerBlacklistDTO;
import com.lipalater.loan.dto.customer.blacklist.PostCustomerBlacklistRequest;
import com.lipalater.loan.dto.customer.blacklist.PutCustomerBlacklistRequest;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Customers Blacklist")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/customer/blacklist")
public class CustomerBlacklistController {

  private final CustomerBlacklistService customerBlacklistService;

  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  @Operation(summary = "createBlacklist")
  public SingleResponse<Result> createBlacklist(
      @RequestBody @Validated PostCustomerBlacklistRequest postCustomerBlacklistRequest) {
    return customerBlacklistService.createBlacklist(postCustomerBlacklistRequest);
  }

  @PutMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  @Operation(summary = "updateBlacklist")
  public SingleResponse<Result> updateBlacklist(@PathVariable("id") Long id,
      @RequestBody @Validated PutCustomerBlacklistRequest putCustomerBlacklistRequest) {
    return customerBlacklistService.updateBlacklist(id, putCustomerBlacklistRequest);
  }

  @GetMapping(value = "/{id}")
  @Operation(summary = "getBlacklistDetail")
  public SingleResponse<CustomerBlacklistDTO> getBlacklistDetail(@PathVariable("id") Long id) {
    return customerBlacklistService.findBlacklistById(id);
  }

  @GetMapping(value = "")
  @Operation(summary = "getBlacklistPage")
  public PageResponse<CustomerBlacklistDTO> getBlacklistPage(PageQuery pageQuery) {
    return customerBlacklistService.page(pageQuery);
  }

  @DeleteMapping(value = "/{id}")
  @Operation(summary = "deleteBlacklist")
  public SingleResponse<Result> deleteBlacklist(@PathVariable("id") Long id) {
    return customerBlacklistService.delete(id);
  }
}
