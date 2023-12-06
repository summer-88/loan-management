package com.lipalater.loan.web.loan;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.loan.FundService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.FundDTO;
import com.lipalater.loan.dto.loan.product.PostFundRequest;
import com.lipalater.loan.dto.loan.product.PutFundRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Funds", description = "Funds are used to track the source of funds for loans.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/funds")
public class FundController {

  private final FundService fundService;

  @Operation(summary = "Retrieve Funds", description = "Returns the list of Funds.")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(produces = APPLICATION_JSON_VALUE)
  public MultiResponse<FundDTO> retrieveFunds() {
    return fundService.retrieveFunds();
  }

  @Operation(summary = "Retrieve a Fund", description = "Returns the details of a Fund.")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<FundDTO> retrieveFund(@PathVariable Long id) {
    return fundService.retrieveFund(id);
  }

  @Operation(summary = "Create a Fund", description = "Create a new Fund.")
  @RequestBody(required = true, content = @Content(schema = @Schema(implementation = PostFundRequest.class)))
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> createFund(PostFundRequest postFundRequest) {
    return fundService.createFund(postFundRequest);
  }

  @Operation(summary = "Update a Fund", description = "Updates the details of a Fund.")
  @RequestBody(required = true, content = @Content(schema = @Schema(implementation = PutFundRequest.class)))
  @ApiResponse(responseCode = "200", description = "OK")
  @PutMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> updateFund(@PathVariable Long id, PutFundRequest putFundRequest) {
    return fundService.updateFund(id, putFundRequest);
  }

}
