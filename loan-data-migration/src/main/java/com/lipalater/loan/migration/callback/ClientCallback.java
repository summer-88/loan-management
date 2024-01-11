package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.ClientDTO;
import com.lipalater.loan.migration.retrofit.RetrofitService;
import com.lipalater.loan.migration.util.FastjsonUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DtoCallback(entity = "client")
@RequiredArgsConstructor
public class ClientCallback implements Callback<ClientDTO> {

    private final Logger logger = LoggerFactory.getLogger(ClientCallback.class);

    private final RetrofitService retrofitService;

    @Override
    public void process(List<ClientDTO> data) {
        logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
        if (!data.isEmpty()) {
            for (ClientDTO datum : data) {
                String item = retrofitService.queryClientDetail(datum.getId());
                logger.info("===> item:{} => {}", datum.getId(), item);

                String identifiers = retrofitService.queryClientIdentifiers(datum.getId());
                logger.info("===> item:{} => {}", datum.getId(), identifiers);

                String accounts = retrofitService.queryClientAccounts(datum.getId());
                logger.info("===> item:{} => {}", datum.getId(), accounts);

                String images = retrofitService.queryClientImages(datum.getId());
                logger.info("===> item:{} => {}", datum.getId(), images);
            }
        }
    }
}
