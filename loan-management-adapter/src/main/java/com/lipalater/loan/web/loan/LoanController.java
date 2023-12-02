package com.lipalater.loan.web.loan;

import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(value = "/loans")
@RequiredArgsConstructor
@RestController
@ApiVersion("1")
public class LoanController {
  public SingleResponse calculateLoanSchedule(@RequestBody LoanSaveCmd loanSaveCmd) {
    return null;
  }
}
