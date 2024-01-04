package com.lipalater.loan.web.system;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.system.CodeService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.shared.Update;
import com.lipalater.loan.dto.system.code.CodeAddCommand;
import com.lipalater.loan.dto.system.code.CodeDTO;
import com.lipalater.loan.dto.system.code.CodeSaveCommand;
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

@Tag(name = "Codes", description = """
    Code and code values: Codes represent a specific category of data, their code values are a specific instance of that category.
    Codes are mostly system defined which means the code itself comes out of the box and cannot be modified however its code values can be. e.g. 'Customer Identifier', it defaults to a code value of 'Passport' but could be 'Drivers License, National Id' etc
    """)
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/codes")
public class CodeController {

  private final CodeService codeService;

  @Operation(summary = "Create a Code", description = """
      Creates a code. Codes created through api are always 'user defined' and so system defined is marked as false.
      """)
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> createCode(
      @RequestBody @Validated CodeAddCommand codeAddCommand) {
    return codeService.saveCode(codeAddCommand);
  }

  @Operation(summary = "Update a Code")
  @ApiResponse(responseCode = "200", description = "OK")
  @PutMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> updateCode(@RequestBody @Validated({
      Update.class}) CodeSaveCommand codeSaveCommand) {
    return codeService.saveCode(codeSaveCommand);
  }

  @Operation(summary = "Retrieve a Code")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<CodeDTO> retrieveCode(@PathVariable("id") Long id) {
    return codeService.retrieveCode(id);
  }

  @Operation(summary = "Retrieve Codes")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(produces = APPLICATION_JSON_VALUE)
  public MultiResponse<CodeDTO> retrieveCodes() {
    return codeService.retrieveCodes();
  }

  @Operation(summary = "Delete a Code")
  @ApiResponse(responseCode = "200", description = "OK")
  @DeleteMapping(value = "/{id}")
  public SingleResponse<Result> deleteCode(@PathVariable("id") Long id) {
    return codeService.delete(id);
  }
}
