package com.lipalater.loan.web.loan;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.loan.RateService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.rate.PostRateRequest;
import com.lipalater.loan.dto.loan.rate.PutRateRequest;
import com.lipalater.loan.dto.loan.rate.RateDto;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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

@Tag(name = "Rates", description = "Rates are used to calculate interest and fees that are charged to a loan.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/rates")
public class RateController {

  private final RateService rateService;

  @Operation(summary = "Retrieve a rate", description = "Retrieve a rate by id")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "{rateId}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<RateDto> retrieveRate(@PathVariable("rateId") Long rateId) {
    return rateService.retrieveRate(rateId);
  }

  @Operation(summary = "Retrieve all rates", description = "Retrieve all rates")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(produces = APPLICATION_JSON_VALUE)
  public MultiResponse<RateDto> retrieveRates() {
    return rateService.retrieveRates();
  }

  @Operation(summary = "Create a rate", description = "Create a rate")
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping(consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> createRate(
      @RequestBody @Validated PostRateRequest postRateRequest) {
    return rateService.createRate(postRateRequest);
  }

  @Operation(summary = "Update a rate", description = "Update a rate")
  @ApiResponse(responseCode = "200", description = "OK")
  @PutMapping(value = "{rateId}", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> updateRate(@PathVariable("rateId") Long rateId,
      @RequestBody @Validated PutRateRequest putRateRequest) {
    return rateService.updateRate(rateId, putRateRequest);
  }


}
