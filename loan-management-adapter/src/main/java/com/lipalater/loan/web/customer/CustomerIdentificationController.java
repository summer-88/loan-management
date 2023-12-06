package com.lipalater.loan.web.customer;

import com.lipalater.loan.api.customer.CustomerIdentificationService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.customer.identification.CustomerIdentificationSaveCmd;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Customers Identification")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/customer/identifiers")
public class CustomerIdentificationController {

  private final CustomerIdentificationService customerIdentificationService;

  @PostMapping(value = "")
  @Operation(summary = "addIdentification")
  public SingleResponse<Result> addIdentification(
      @RequestBody @Validated CustomerIdentificationSaveCmd customerIdentificationSaveCmd) {
    return customerIdentificationService.saveIdentification(customerIdentificationSaveCmd);
  }

  @DeleteMapping(value = "/{id}")
  @Operation(summary = "deleteIdentification")
  public SingleResponse<Result> deleteIdentification(@PathVariable("id") Long id) {
    return customerIdentificationService.delete(id);
  }
}
