package com.lipalater.loan.web.loan;

import com.lipalater.loan.api.version.ApiVersion;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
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

}
