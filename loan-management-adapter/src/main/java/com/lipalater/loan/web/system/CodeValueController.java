package com.lipalater.loan.web.system;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.system.CodeValueService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.shared.Update;
import com.lipalater.loan.dto.system.codevalue.CodeValueAddCommand;
import com.lipalater.loan.dto.system.codevalue.CodeValueDTO;
import com.lipalater.loan.dto.system.codevalue.CodeValueSaveCommand;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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

@Tag(name = "Code Values", description = """
    Code and code values: Codes represent a specific category of data, their code values are a specific instance of that category.
    Codes are mostly system defined which means the code itself comes out of the box and cannot be modified however its code values can be. e.g. 'Customer Identifier', it defaults to a code value of 'Passport' but could be 'Drivers License, National Id' etc
    """)
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/codevalues")
public class CodeValueController {

  private final CodeValueService codeValueService;

  @Operation(summary = "Create a Code Value")
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> createCodeValue(
      @RequestBody @Validated CodeValueAddCommand codeValueAddCommand) {
    return codeValueService.saveCodeValue(codeValueAddCommand);
  }

  @Operation(summary = "Update a Code Value")
  @ApiResponse(responseCode = "200", description = "OK")
  @PutMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> updateCodeValue(@RequestBody @Validated({
      Update.class}) CodeValueSaveCommand codeValueSaveCommand) {
    return codeValueService.saveCodeValue(codeValueSaveCommand);
  }

  @Operation(summary = "Retrieve a Code Value")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/{codeValueId}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<CodeValueDTO> retrieveCodeValue(
      @PathVariable("codeValueId") Long codeValueId) {
    return codeValueService.retrieveCodeValue(codeValueId);
  }

  @Operation(summary = "Retrieve Code Values By Code Id")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/codeId/{codeId}", produces = APPLICATION_JSON_VALUE)
  public MultiResponse<CodeValueDTO> retrieveCodeValues(@PathVariable("codeId") Long codeId) {
    return codeValueService.retrieveCodeValues(codeId);
  }

  @Operation(summary = "Delete a Code Value")
  @ApiResponse(responseCode = "200", description = "OK")
  @DeleteMapping(value = "/{codeValueId}")
  public SingleResponse<Result> deleteCodeValue(@PathVariable("codeValueId") Long codeValueId) {
    return codeValueService.delete(codeValueId);
  }

  @Operation(summary = "Retrieve Code Values By Code Name")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/codeName/{codeName}", produces = APPLICATION_JSON_VALUE)
  public MultiResponse<CodeValueDTO> retrieveCodeValuesByName(
      @PathVariable("codeName") String codeName) {
    return codeValueService.retrieveCodeValuesByName(codeName);
  }
}
