package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.AccounttransfersDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DtoCallback(entity = "accounttransfers")
public class AccounttransfersCallback implements Callback<AccounttransfersDTO> {
    private final Logger logger = LoggerFactory.getLogger(AccounttransfersCallback.class);

    @Override
    public void process(List<AccounttransfersDTO> data) {
        logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
    }
}
