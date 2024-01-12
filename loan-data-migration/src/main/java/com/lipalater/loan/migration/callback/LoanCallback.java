package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.LoanDTO;
import com.lipalater.loan.migration.retrofit.RetrofitService;
import com.lipalater.loan.migration.util.FastjsonUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DtoCallback(entity = "loan")
@RequiredArgsConstructor
public class LoanCallback implements Callback<LoanDTO> {

    private final Logger logger = LoggerFactory.getLogger(LoanCallback.class);

    private final RetrofitService retrofitService;

    @Override
    public void process(List<LoanDTO> data) {
        logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
        if (!data.isEmpty()) {
            for (LoanDTO datum : data) {
                String item = retrofitService.queryLoanDetail(datum.getId());
                logger.info("===> item:{} => {}", datum.getId(), item);

                String transactions = retrofitService.queryLoanTransactions(datum.getId());
                logger.info("===> item:{} => {}", datum.getId(), transactions);

                String charges = retrofitService.queryLoanCharges(datum.getId());
                logger.info("===> item:{} => {}", datum.getId(), charges);

                String guarantors = retrofitService.queryLoanGuarantors(datum.getId());
                logger.info("===> item:{} => {}", datum.getId(), guarantors);

                String collaterals = retrofitService.queryLoanCollaterals(datum.getId());
                logger.info("===> item:{} => {}", datum.getId(), collaterals);
            }
        }
    }
}
