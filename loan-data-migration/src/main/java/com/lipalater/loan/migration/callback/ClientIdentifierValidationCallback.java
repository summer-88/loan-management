package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.ClientIdentifierValidationDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DtoCallback(entity = "client-identifier-validation")
public class ClientIdentifierValidationCallback implements Callback<ClientIdentifierValidationDTO> {

    private final Logger logger = LoggerFactory.getLogger(ClientIdentifierValidationCallback.class);

    @Override
    public void process(List<ClientIdentifierValidationDTO> data) {
        logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
    }
}
