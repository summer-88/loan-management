package com.lipalater.loan.web.loan;

import com.lipalater.loan.api.loan.LoanChargeProductService;
import com.lipalater.loan.api.version.ApiVersion;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(value = "/loanproduct")
@RequiredArgsConstructor
@RestController
@ApiVersion("1")
public class LoanChargeProductController {
  private final LoanChargeProductService loanChargeProductService;



}
