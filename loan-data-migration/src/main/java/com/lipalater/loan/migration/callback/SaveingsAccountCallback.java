package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.SaveingsAccountDTO;
import com.lipalater.loan.migration.retrofit.RetrofitService;
import com.lipalater.loan.migration.util.FastjsonUtil;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@DtoCallback(entity = "savingsaccounts")
@RequiredArgsConstructor
@Slf4j
public class SaveingsAccountCallback implements Callback<SaveingsAccountDTO> {

  private final RetrofitService retrofitService;

  @Override
  public void process(List<SaveingsAccountDTO> data) {
    log.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
    if (!data.isEmpty()) {
      for (SaveingsAccountDTO datum : data) {
        String item = retrofitService.querySavingsAccountsDetail(datum.getId());
        log.info("===> item:{} => {}", datum.getId(), item);

        String transactions = retrofitService.querySavingsAccountsTransactions(datum.getId());
        log.info("===> item:{} => {}", datum.getId(), transactions);

        String charges = retrofitService.querySavingsAccountsCharges(datum.getId());
        log.info("===> item:{} => {}", datum.getId(), charges);
      }
    }
  }
}
