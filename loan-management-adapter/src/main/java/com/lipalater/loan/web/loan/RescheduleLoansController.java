package com.lipalater.loan.web.loan;

import com.lipalater.loan.api.version.ApiVersion;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Reschedule Loans", description = "Capabilities include rescheduling a loan. A reschedule of a loan is really a 'reversal' of existing loan followed by creation of a new loan with the provided details.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/rescheduleLoans")
public class RescheduleLoansController {

  @Operation(summary = "Create a Loan Reschedule Request", description = """
      Creates a Loan Reschedule Request
      """)
  @PostMapping
  public void createLoanRescheduleRequest() {
  }
}
