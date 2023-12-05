package com.lipalater.loan.web.loan;

import com.lipalater.loan.api.loan.LoanChargeProductService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.PostChargesRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/charges")
public class LoanChargeProductController {

  private final LoanChargeProductService loanChargeProductService;

  @PostMapping
  public SingleResponse<Result> create(PostChargesRequest postChargesRequest) {
    return loanChargeProductService.create(postChargesRequest);
  }

}
