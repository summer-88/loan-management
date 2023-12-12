package com.lipalater.loan.web.organization;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.organization.CurrencyService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.organization.currency.GetCurrenciesResponse;
import com.lipalater.loan.dto.organization.currency.PutCurrenciesRequest;
import com.lipalater.loan.dto.shared.Response;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Currencies", description = "Application related configuration around viewing/updating the currencies permitted for use within the MFI.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/currencies")
public class CurrencyController {

  private final CurrencyService currencyService;

  @Operation(summary = "Retrieve Currency Configuration", description = """
      Returns the list of currencies permitted for use AND the list of currencies not selected (but available for selection).
            
      Example Requests:
            
      currencies
      """)
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(produces = APPLICATION_JSON_VALUE)
  public SingleResponse<GetCurrenciesResponse> getCurrencies() {
    return currencyService.getCurrencies();
  }

  @Operation(summary = "Update Currency Configuration", description = "Updates the list of currencies permitted for use.")
  @ApiResponse(responseCode = "200", description = "OK")
  @RequestBody(required = true, content = @Content(schema = @Schema(implementation = PutCurrenciesRequest.class)))
  @PutMapping(consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
  public Response updateCurrencies(PutCurrenciesRequest putCurrenciesRequest) {
    return currencyService.updateCurrencies(putCurrenciesRequest);
  }


}
