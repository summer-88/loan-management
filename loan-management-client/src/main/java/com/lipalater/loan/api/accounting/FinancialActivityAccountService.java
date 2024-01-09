package com.lipalater.loan.api.accounting;

import com.lipalater.loan.dto.accounting.financial.PostFinancialActivityAccountRequest;
import com.lipalater.loan.dto.accounting.financial.PutFinancialActivityAccountRequest;
import com.lipalater.loan.dto.accounting.journal.FinancialActivityAccountDTO;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface FinancialActivityAccountService {

  SingleResponse<Result> createFinancialActivityAccount(
      PostFinancialActivityAccountRequest postFinancialActivityAccountRequest);

  SingleResponse<Result> updateFinancialActivityAccount(Long id,
      PutFinancialActivityAccountRequest putFinancialActivityAccountRequest);

  SingleResponse<FinancialActivityAccountDTO> retrieveFinancialActivityAccount(Long id);

  MultiResponse<FinancialActivityAccountDTO> retrieveAllFinancialActivityAccount();

  SingleResponse<Result> delete(Long id);
}
