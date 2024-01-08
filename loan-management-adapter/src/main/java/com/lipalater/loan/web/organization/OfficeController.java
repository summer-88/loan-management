package com.lipalater.loan.web.organization;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.organization.OfficeService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.office.OfficeDTO;
import com.lipalater.loan.dto.organization.office.OfficeListQry;
import com.lipalater.loan.dto.organization.office.PostOfficeRequest;
import com.lipalater.loan.dto.organization.office.PutOfficeRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Offices", description = "Offices are used to model an MFIs structure. A hierarchical representation of offices is supported. There will always be at least one office (which represents the MFI or an MFIs head office). All subsequent offices added must have a parent office.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/office")
public class OfficeController {

  private final OfficeService officeService;

  @PostMapping(value = "", produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  @Operation(summary = "createOffice")
  public SingleResponse<Result> createOffice(
      @RequestBody @Validated PostOfficeRequest postOfficeRequest) {
    return officeService.createOffice(postOfficeRequest);
  }

  @PutMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  @Operation(summary = "updateOffice")
  public SingleResponse<Result> updateOffice(@PathVariable("id") Long id,
      @RequestBody @Validated PutOfficeRequest putOfficeRequest) {
    return officeService.updateOffice(id, putOfficeRequest);
  }

  @GetMapping(value = "/{id}")
  @Operation(summary = "getOfficeDetail")
  public SingleResponse<OfficeDTO> getOfficeDetail(@PathVariable("id") Long id) {
    return officeService.findOfficeById(id);
  }

  @GetMapping(value = "")
  @Operation(summary = "getOfficePage")
  public PageResponse<OfficeDTO> getOfficePage(OfficeListQry officeListQry) {
    return officeService.page(officeListQry);
  }

  @GetMapping(value = "/list")
  @Operation(summary = "getOfficeList")
  public MultiResponse<OfficeDTO> getOfficeList() {
    return officeService.list();
  }
}
