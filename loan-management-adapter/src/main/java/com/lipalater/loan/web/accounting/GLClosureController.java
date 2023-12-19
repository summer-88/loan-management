package com.lipalater.loan.web.accounting;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.accounting.GLClosureService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureAddCommand;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureDTO;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureListQry;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureUpdateCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.Add;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.shared.Update;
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

@Tag(name = "Accounting Closure", description = """
        An accounting closure indicates that no more journal entries may be logged (or reversed) in the system, either manually or via the portfolio with an entry date prior to the defined closure date
    Field Descriptions
    closingDate
        The date for which the accounting closure is defined
    officeId
        The identifer of the branch for which accounting has been closed
    comments
    Description associated with an Accounting closure")
    """)
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/glclosures")
public class GLClosureController {

  private final GLClosureService glClosureService;

  @Operation(summary = "Create an Accounting Closure", description = "Mandatory Fields\n"
      + "officeId,closingDate")
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> createGLClosure(
      @RequestBody @Validated({
          Add.class}) GLClosureAddCommand glClosureAddCommand) {
    return glClosureService.saveGLClosure(glClosureAddCommand);
  }

  @Operation(summary = "Update an Accounting Closure", description = "Once an accounting closure is created, only the comments associated with it may be edited")
  @ApiResponse(responseCode = "200", description = "OK")
  @PutMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> updateGLClosure(@RequestBody @Validated({
      Update.class}) GLClosureUpdateCommand glClosureUpdateCommand) {
    return glClosureService.saveGLClosure(glClosureUpdateCommand);
  }

  @Operation(summary = "Retrieve an Accounting Closure")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<GLClosureDTO> retrieveClosure(@PathVariable("id") Long id) {
    return glClosureService.retrieveClosure(id);
  }

  @Operation(summary = "List Accounting closures")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(produces = APPLICATION_JSON_VALUE)
  public MultiResponse<GLClosureDTO> retrieveAllClosures(GLClosureListQry glClosureListQry) {
    return glClosureService.retrieveAllClosures(glClosureListQry);
  }

  @Operation(summary = "Delete an accounting closure", description = "Note: Only the latest accounting closure associated with a branch may be deleted.")
  @ApiResponse(responseCode = "200", description = "OK")
  @DeleteMapping(value = "/{id}")
  public SingleResponse<Result> deleteGLClosure(@PathVariable("id") Long id) {
    return glClosureService.delete(id);
  }
}
