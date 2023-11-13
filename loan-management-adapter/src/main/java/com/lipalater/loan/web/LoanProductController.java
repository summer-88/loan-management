package com.lipalater.loan.web;

import com.lipalater.loan.api.LoanProductService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.LoanProductListQry;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.LoanProductDTO;
import com.lipalater.loan.dto.loan.LoanProductSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequestMapping(value = "/loan/product")
@RequiredArgsConstructor
@RestController
@ApiVersion("1")
public class LoanProductController {

    private final LoanProductService loanProductService;

    @PostMapping(value = "/save")
    public SingleResponse<Result> saveProduct(@RequestBody LoanProductSaveCmd loanProductSaveCmd){
        return loanProductService.saveLoanProduct(loanProductSaveCmd);
    }

    @GetMapping(value = "/detail")
    public SingleResponse<LoanProductDTO> detail(@RequestParam Integer id) {
        return loanProductService.detail(id);
    }

    @PostMapping(value = "/changeStatus")
    public SingleResponse<Result> changeStatus(@RequestParam Integer id, @RequestParam String status){
        return loanProductService.changeStatus(id, status);
    }

    @GetMapping(value = "/list")
    public PageResponse<LoanProductDTO> list(LoanProductListQry loanProductListQry) {
        return loanProductService.list(loanProductListQry);
    }
}
