package com.lipalater.loan.web.loan;

import com.lipalater.loan.api.version.ApiVersion;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Loan Charges", description = """
    Its typical for MFIs to add extra costs for their loan products. They can be either Fees or Penalties.
    Loan Charges are instances of Charges and represent either fees and penalties for loan products.
    Refer Charges for documentation of the various properties of a charge,
    Only additional properties ( specific to the context of a Charge being associated with a Loan) are described here
    """)
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/loans/{loanId}/charges")
public class LoanChargesController {

  @Operation(summary = "List Loan Charges", description = """
      It lists all the Loan Charges specific to a Loan
            
      Example Requests:
            
      loans/1/charges""")
  @GetMapping
  public String retrieveAllLoanCharges(@PathVariable("loanId") Long loanId) {
    return "Loan Charges";
  }

  @Operation(summary = "Retrieve a Loan Charge", description = """
      Retrieves Loan Charge according to the Loan ID and Charge ID
      Example Requests:
            
      /loans/1/charges/1
      """)
  @GetMapping("{chargeId}")
  public String retrieveLoanCharge(@PathVariable("loanId") Long loanId,
      @PathVariable("chargeId") Long chargeId) {
    return "Loan Charges";
  }

  @Operation(summary = "Create a Loan Charge", description = "It Creates a Loan Charge")
  @PostMapping
  public String executeLoanCharge(@PathVariable("loanId") Long loanId) {
    return "Loan Charges";
  }

  @Operation(summary = "Update a Loan Charge", description = "Currently Loan Charges may be updated only if the Loan is not yet approved")
  @PutMapping("{chargeId}")
  public String updateLoanCharge(@PathVariable("loanId") Long loanId,
      @PathVariable("chargeId") Long chargeId) {
    return "Loan Charges";
  }

  @Operation(summary = "Pay Loan Charge", description = "Loan Charge will be paid if the loan is linked with a savings account")
  @PostMapping("{chargeId}")
  public String executeLoanCharge(@PathVariable("loanId") Long loanId,
      @PathVariable("chargeId") Long chargeId) {
    return "Loan Charges";
  }

  @Operation(summary = "Delete a Loan Charge", description = "Note: Currently, A Loan Charge may only be removed from Loans that are not yet approved.")
  @DeleteMapping("{chargeId}")
  public String deleteLoanCharge(@PathVariable("loanId") Long loanId,
      @PathVariable("chargeId") Long chargeId) {
    return "Loan Charges";
  }

}
