package com.lipalater.loan.api.accounting;

import com.lipalater.loan.dto.accounting.journal.FinancialActivityAccountDTO;
import com.lipalater.loan.dto.accounting.journal.FinancialActivityAccountSaveCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface FinancialActivityAccountService {

  SingleResponse<Result> saveFinancialActivityAccount(
      FinancialActivityAccountSaveCommand financialActivityAccountSaveCommand);

  SingleResponse<FinancialActivityAccountDTO> retrieveFinancialActivityAccount(Long id);

  MultiResponse<FinancialActivityAccountDTO> retrieveAllFinancialActivityAccount();

  SingleResponse<Result> delete(Long id);
}
