package com.lipalater.loan.web.accounting;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.accounting.AccrualService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.accounting.accrual.PostPeriodicAccrualRequest;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Periodic Accrual Accounting", description = "Periodic Accrual is to accrue the loan income till the specific date or till batch job scheduled time")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/runaccruals")
public class AccrualController {

  private final AccrualService accrualService;

  @Operation(summary = "Executes Periodic Accrual Accounting")
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> executePeriodicAccrualAccounting(
      @RequestBody @Validated PostPeriodicAccrualRequest postPeriodicAccrualRequest) {
    return accrualService.executePeriodicAccrualAccounting(postPeriodicAccrualRequest);
  }
}
