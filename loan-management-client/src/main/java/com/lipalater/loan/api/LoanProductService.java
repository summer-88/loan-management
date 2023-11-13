package com.lipalater.loan.api;

import com.lipalater.loan.dto.LoanProductListQry;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.LoanProductDTO;
import com.lipalater.loan.dto.loan.LoanProductSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface LoanProductService {

    SingleResponse<Result> saveLoanProduct(LoanProductSaveCmd loanProductSaveCmd);

    SingleResponse<LoanProductDTO> detail(Integer id);

    SingleResponse<Result> changeStatus(Integer id, String status);

    PageResponse<LoanProductDTO> list(LoanProductListQry loanProductListQry);
}
