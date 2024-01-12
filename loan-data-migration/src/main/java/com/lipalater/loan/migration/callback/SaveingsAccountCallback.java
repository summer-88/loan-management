package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.SaveingsAccountDTO;
import com.lipalater.loan.migration.retrofit.RetrofitService;
import com.lipalater.loan.migration.util.FastjsonUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DtoCallback(entity = "savingsaccounts")
@RequiredArgsConstructor
public class SaveingsAccountCallback implements Callback<SaveingsAccountDTO> {

    private final Logger logger = LoggerFactory.getLogger(SaveingsAccountCallback.class);

    private final RetrofitService retrofitService;

    @Override
    public void process(List<SaveingsAccountDTO> data) {
        logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
        if (!data.isEmpty()) {
            for (SaveingsAccountDTO datum : data) {
                String item = retrofitService.querySavingsAccountsDetail(datum.getId());
                logger.info("===> item:{} => {}", datum.getId(), item);

                String transactions = retrofitService.querySavingsAccountsTransactions(datum.getId());
                logger.info("===> item:{} => {}", datum.getId(), transactions);

                String charges = retrofitService.querySavingsAccountsCharges(datum.getId());
                logger.info("===> item:{} => {}", datum.getId(), charges);
            }
        }
    }
}
