package com.lipalater.loan.web.loan;

import com.lipalater.loan.api.version.ApiVersion;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Loan Collateral", description = "In lending agreements, collateral is a borrower's pledge of specific property to a lender, to secure repayment of a loan. The collateral serves as protection for a lender against a borrower's default - that is, any borrower failing to pay the principal and interest under the terms of a loan obligation. If a borrower does default on a loan (due to insolvency or other event), that borrower forfeits (gives up) the property pledged as collateral - and the lender then becomes the owner of the collateral")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/loans/{loanId}/collaterals")
public class CollateralsController {

  @Operation(summary = "List Loan Collaterals", description = """
      Example Requests:
            
      loans/1/collaterals
      """)
  @GetMapping
  public String retrieveCollateralDetails(@PathVariable("loanId") Long loanId) {
    return "Collateral details for loan with id " + loanId;
  }
}
