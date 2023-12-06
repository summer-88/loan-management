package com.lipalater.loan.web.customer;

import com.lipalater.loan.api.version.ApiVersion;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(value = "/customer/identifiers")
@RequiredArgsConstructor
@RestController
@ApiVersion("1")
public class CustomerIdentificationController {

//  @PostMapping(value = "")
//  @Operation(summary = "addIdentification")
//  public SingleResponse<Result> addIdentification(@RequestBody @Validated RoleSaveCmd roleSaveCmd) {
//    return roleService.saveRole(roleSaveCmd);
//  }
}
