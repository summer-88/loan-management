package com.lipalater.loan.app.loan;

import com.lipalater.loan.api.LoanProductService;
import com.lipalater.loan.app.loan.executor.LoanProductQueryExecutor;
import com.lipalater.loan.app.loan.executor.LoanProductSaveCmdExe;
import com.lipalater.loan.dto.LoanProductListQry;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.LoanProductDTO;
import com.lipalater.loan.dto.loan.LoanProductSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class LoanProductServiceImpl implements LoanProductService {

    private final LoanProductSaveCmdExe loanProductSaveCmdExe;

    private final LoanProductQueryExecutor loanProductQueryExecutor;

    @Override
    public SingleResponse<Result> saveLoanProduct(LoanProductSaveCmd loanProductSaveCmd) {
        return loanProductSaveCmdExe.execute(loanProductSaveCmd);
    }

    @Override
    public SingleResponse<LoanProductDTO> detail(Integer id) {
        return loanProductQueryExecutor.execute(id);
    }

    @Override
    public SingleResponse<Result> changeStatus(Integer id, String status) {
        return loanProductSaveCmdExe.executeStatus(id, status);
    }

    @Override
    public PageResponse<LoanProductDTO> list(LoanProductListQry loanProductListQry) {
        return loanProductQueryExecutor.list(loanProductListQry);
    }
}
