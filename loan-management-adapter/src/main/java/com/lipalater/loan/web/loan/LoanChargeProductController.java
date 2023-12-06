package com.lipalater.loan.web.loan;

import com.lipalater.loan.api.loan.LoanChargeProductService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.PostChargesRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Tag(name = "Loan Charge Products", description = """
    At present we support defining charges for use with Client accounts and both loan and saving products.
    These are typically Fees or Penalties.
    """)
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/charges")
public class LoanChargeProductController {

  private final LoanChargeProductService loanChargeProductService;

  @Operation(summary = "Create/Define a Charge", description = "Define a new charge that can later be associated with loans and savings through their respective product definitions or directly on each account instance.")
  @RequestBody(required = true, content = @Content(schema = @Schema(implementation = PostChargesRequest.class)))
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping
  public SingleResponse<Result> create(PostChargesRequest postChargesRequest) {
    return loanChargeProductService.create(postChargesRequest);
  }

}
