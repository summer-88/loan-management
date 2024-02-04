package com.lipalater.loan.web.loan;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import cn.hutool.core.date.DateUtil;
import com.lipalater.loan.api.loan.LoanScheduleService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.loan.account.LoanRepaymentScheduleDto;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.util.pdf.RepaymentScheduleJob;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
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

  private final LoanScheduleService loanScheduleService;

  private final RepaymentScheduleJob repaymentScheduleJob;

  @Operation(summary = "Calculate loan repayment schedule based on Loan term variations", description = """
      Calculate loan repayment schedule based on Loan term variations:
            
      Mandatory Fields: exceptions,locale,dateFormat""")
  @PostMapping("calculateLoanSchedule")
  public String calculateLoanScheduleBaseOnLoanTermVariations(
      @PathVariable("loanId") String loanId) {
    return "Loan Schedule";
  }

  @Operation(summary = "Updates loan repayment schedule based on Loan term variations", description = """
      Updates loan repayment schedule based on Loan term variations:
            
      Mandatory Fields: exceptions,locale,dateFormat""")
  @PostMapping("addVariations")
  public String addVariations(@PathVariable("loanId") Long loanId) {
    return "Loan Schedule";
  }

  @Operation(summary = "Updates loan repayment schedule by removing Loan term variations", description = """
      Updates loan repayment schedule by removing Loan term variations:
            
      It updates the loan repayment schedule by removing Loan term variations
            
      Showing request/response for 'Updates loan repayment schedule by removing Loan term variations'""")
  @PostMapping("deleteVariations")
  public String deleteVariations(@PathVariable("loanId") Long loanId) {
    return "Loan Schedule";
  }

  @Operation(summary = "Retrieve Loan Reschedule Payment")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(produces = APPLICATION_JSON_VALUE)
  public SingleResponse<LoanRepaymentScheduleDto> retrieveLoanReschedulePayment(
      @PathVariable("loanId") Long loanId) {
    return loanScheduleService.retrieveLoanReschedulePayment(loanId);
  }

  @GetMapping(value = "/export/{loanId}")
  @Operation(summary = "exportRepaymentSchedule")
  public void exportRepaymentSchedule(@PathVariable("loanId") Long loanId, HttpServletResponse response) {
    repaymentScheduleJob.download(response, "loan_repayment_schedule_" + DateUtil.formatDate(new Date()), Map.of("loanId", loanId));
  }
}
