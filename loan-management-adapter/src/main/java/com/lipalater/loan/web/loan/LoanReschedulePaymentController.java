package com.lipalater.loan.web.loan;

import com.lipalater.loan.api.version.ApiVersion;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Reschedule Loans", description = "")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/rescheduleloans")
public class LoanReschedulePaymentController {

//  @Operation(summary = "Retrieve a Loan")
//  @ApiResponse(responseCode = "200", description = "OK")
//  @GetMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE)
//  public SingleResponse<LoanDetailDto> retrieveLoan(@PathVariable("id") Long id) {
//    return loanService.retrieveLoan(id);
//  }
}
