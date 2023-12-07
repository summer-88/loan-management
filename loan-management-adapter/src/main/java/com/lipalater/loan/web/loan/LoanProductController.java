package com.lipalater.loan.web.loan;

import com.lipalater.loan.api.loan.LoanProductService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.LoanProductDTO;
import com.lipalater.loan.dto.loan.product.LoanProductListQry;
import com.lipalater.loan.dto.loan.product.LoanProductSaveCmd;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Loan Products", description = "A Loan product is a template that is used when creating a loan. Much of the template definition can be overridden during loan creation.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/loanProducts")
public class LoanProductController {

  private final LoanProductService loanProductService;

  @PostMapping(value = "")
  @Operation(summary = "saveProductInfo")
  public SingleResponse<Result> saveProductInfo(
      @RequestBody LoanProductSaveCmd loanProductSaveCmd) {
    return loanProductService.saveLoanProduct(loanProductSaveCmd);
  }

  @GetMapping(value = "/{id}")
  @Operation(summary = "getProductDetail")
  public SingleResponse<LoanProductDTO> getProductDetail(@PathVariable("id") Long id) {
    return loanProductService.detail(id);
  }

  @PostMapping(value = "/changeStatus")
  @Operation(summary = "changeProductStatus")
  public SingleResponse<Result> changeProductStatus(@RequestParam Long id,
      @RequestParam String status) {
    return loanProductService.changeStatus(id, status);
  }

  @GetMapping(value = "")
  @Operation(summary = "getProductPage")
  public PageResponse<LoanProductDTO> getProductPage(LoanProductListQry loanProductListQry) {
    return loanProductService.page(loanProductListQry);
  }
}
