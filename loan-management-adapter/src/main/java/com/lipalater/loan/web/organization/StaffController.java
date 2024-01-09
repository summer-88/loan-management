package com.lipalater.loan.web.organization;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.organization.StaffService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.staff.PostStaffRequest;
import com.lipalater.loan.dto.organization.staff.PutStaffRequest;
import com.lipalater.loan.dto.organization.staff.StaffDTO;
import com.lipalater.loan.dto.organization.staff.StaffListQry;
import com.lipalater.loan.dto.organization.staff.StaffOfficeListQry;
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

@Tag(name = "Staff", description = "Allows you to model staff members. At present the key role of significance is whether this staff member is a loan officer or not.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/staff")
public class StaffController {

  private final StaffService staffService;

  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  @Operation(summary = "createStaff")
  public SingleResponse<Result> createStaff(
      @RequestBody @Validated PostStaffRequest postStaffRequest) {
    return staffService.createStaff(postStaffRequest);
  }

  @PutMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  @Operation(summary = "updateStaff")
  public SingleResponse<Result> updateStaff(@PathVariable("id") Long id,
      @RequestBody PutStaffRequest putStaffRequest) {
    return staffService.updateStaff(id, putStaffRequest);
  }

  @GetMapping(value = "/{id}")
  @Operation(summary = "getStaffDetail")
  public SingleResponse<StaffDTO> getStaffDetail(@PathVariable("id") Long id) {
    return staffService.findById(id);
  }

  @GetMapping(value = "")
  @Operation(summary = "getStaffPage")
  public PageResponse<StaffDTO> getStaffPage(StaffListQry staffListQry) {
    return staffService.page(staffListQry);
  }

  @GetMapping(value = "/office")
  @Operation(summary = "getOfficeStaffList")
  public MultiResponse<StaffDTO> getOfficeStaffList(StaffOfficeListQry staffOfficeListQry) {
    return staffService.getOfficeStaffList(staffOfficeListQry);
  }
}
