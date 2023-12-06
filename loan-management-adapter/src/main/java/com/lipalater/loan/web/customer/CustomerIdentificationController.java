package com.lipalater.loan.web.customer;

import com.lipalater.loan.api.version.ApiVersion;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Tag(name = "Customer Identifiers", description = "Customer Identifiers are used to identify a customer. They are used to uniquely identify a customer.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/customer/identifiers")
public class CustomerIdentificationController {

//  @PostMapping(value = "")
//  @Operation(summary = "addIdentification")
//  public SingleResponse<Result> addIdentification(@RequestBody @Validated RoleSaveCmd roleSaveCmd) {
//    return roleService.saveRole(roleSaveCmd);
//  }
}
