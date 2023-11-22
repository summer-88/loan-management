package com.lipalater.loan.web;

import com.lipalater.loan.api.OfficeService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.office.OfficeSaveCmd;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(value = "/office")
@RequiredArgsConstructor
@RestController
@ApiVersion("1")
public class OfficeController {

  private final OfficeService officeService;

  @PostMapping(value = "/save")
  @Operation(summary = "saveOffice")
  public SingleResponse<Result> saveOffice(@RequestBody @Validated OfficeSaveCmd officeSaveCmd){
    return officeService.saveOffice(officeSaveCmd);
  }
}
