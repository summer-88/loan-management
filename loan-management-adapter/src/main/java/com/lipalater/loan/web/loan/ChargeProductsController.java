package com.lipalater.loan.web.loan;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.loan.ChargeProductService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.charge.ChargeProductDto;
import com.lipalater.loan.dto.loan.charge.PostChargeProductRequest;
import com.lipalater.loan.dto.loan.charge.PutChargeProductRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Tag(name = "Loan Charge Products", description = """
    At present we support defining charges for use with Client accounts and both loan and saving products.
    These are typically Fees or Penalties.
    """)
@Slf4j
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/charges")
public class ChargeProductsController {

  private final ChargeProductService chargeProductService;

  @Operation(summary = "Retrieve a Charge", description = """
      Returns the details of a defined Charge.
            
      Example Requests:
            
      charges/1""")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/{id}", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
  public SingleResponse<ChargeProductDto> retrieveCharge(@PathVariable("id") Long id) {
    return chargeProductService.retrieveCharge(id);
  }

  @Operation(summary = "Retrieve Charges", description = """
      Returns the list of defined charges.
            
      Example Requests:
            
      charges""")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
  public MultiResponse<ChargeProductDto> retrieveAllCharges() {
    return chargeProductService.retrieveAllCharges();
  }

  @Operation(summary = "Create/Define a Charge", description = "Define a new charge that can later be associated with loans and savings through their respective product definitions or directly on each account instance.")
  @RequestBody(required = true, content = @Content(schema = @Schema(implementation = PostChargeProductRequest.class)))
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> createCharge(PostChargeProductRequest postChargeProductRequest) {
    return chargeProductService.createCharge(postChargeProductRequest);
  }

  @Operation(summary = "Update a Charge", description = "Updates the details of a Charge.")
  @RequestBody(required = true, content = @Content(schema = @Schema(implementation = PutChargeProductRequest.class)))
  @ApiResponse(responseCode = "200", description = "OK")
  @PutMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> updateCharge(@PathVariable("id") Long id,
      PutChargeProductRequest putChargeProductRequest) {
    return chargeProductService.updateCharge(id, putChargeProductRequest);
  }

  @Operation(summary = "Delete a Charge", description = "Deletes a Charge.")
  @ApiResponse(responseCode = "200", description = "OK")
  @DeleteMapping(value = "/{id}", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> deleteCharge(@PathVariable("id") Long id) {
    return chargeProductService.deleteCharge(id);
  }

}
