package com.lipalater.loan.web.loan;

import com.lipalater.loan.api.version.ApiVersion;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Loan Rescheduling", description = "Loan Term Variations provides the ability to change due dates, amounts and number of instalments before loan approval.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/loans/{loanId}/schedule")
public class LoanScheduleController {

  @Operation(summary = "Calculate loan repayment schedule based on Loan term variations", description = """
      Calculate loan repayment schedule based on Loan term variations:
            
      Mandatory Fields: exceptions,locale,dateFormat""")
  @PostMapping("calculateLoanSchedule")
  public String calculateLoanScheduleBaseOnLoanTermVariations(@PathVariable("loanId") String loanId) {
    return "Loan Schedule";
  }

  @Operation(summary = "Updates loan repayment schedule based on Loan term variations", description = """
      Updates loan repayment schedule based on Loan term variations:
            
      Mandatory Fields: exceptions,locale,dateFormat""")
  @PostMapping("addVariations")
  public String addVariations(@PathVariable("loanId") String loanId) {
    return "Loan Schedule";
  }

  @Operation(summary = "Updates loan repayment schedule by removing Loan term variations", description = """
      Updates loan repayment schedule by removing Loan term variations:
            
      It updates the loan repayment schedule by removing Loan term variations
            
      Showing request/response for 'Updates loan repayment schedule by removing Loan term variations'""")
  @PostMapping("deleteVariations")
  public String deleteVariations(@PathVariable("loanId") String loanId) {
    return "Loan Schedule";
  }

}
