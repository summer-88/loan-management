package com.lipalater.loan.migration.callback;

import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.infrastructure.loan.repository.LoanJpaRepository;
import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.LoanDTO;
import com.lipalater.loan.migration.dto.LoanDetailDTO;
import com.lipalater.loan.migration.retrofit.RetrofitService;
import com.lipalater.loan.migration.util.FastjsonUtil;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@DtoCallback(entity = "loan")
@RequiredArgsConstructor
@Slf4j
public class LoanCallback implements Callback<LoanDTO> {

  private final RetrofitService retrofitService;

  private final LoanJpaRepository loanJpaRepository;

  @Override
  public void process(List<LoanDTO> data) {
    log.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
    if (!data.isEmpty()) {
      for (LoanDTO datum : data) {
        String item = retrofitService.queryLoanDetail(datum.getId());
        log.info("===> item:{} => {}", datum.getId(), item);
        LoanDetailDTO dto = FastjsonUtil.json2bean(item, LoanDetailDTO.class);

        Loan loan = new Loan();
        loan.setId((long) dto.getId());
        loan.setAccountNumber(dto.getAccountNo());
        loan.setLoanCounter(dto.getLoanCounter());
        loan.setTopup(dto.isIsTopup());
        loan.setNpa(dto.isIsNPA());

        loanJpaRepository.save(loan);

        String transactions = retrofitService.queryLoanTransactions(datum.getId());
        log.info("===> item:{} => {}", datum.getId(), transactions);

        String charges = retrofitService.queryLoanCharges(datum.getId());
        log.info("===> item:{} => {}", datum.getId(), charges);

        String guarantors = retrofitService.queryLoanGuarantors(datum.getId());
        log.info("===> item:{} => {}", datum.getId(), guarantors);

        String collaterals = retrofitService.queryLoanCollaterals(datum.getId());
        log.info("===> item:{} => {}", datum.getId(), collaterals);
      }
    }
  }
}
