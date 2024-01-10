package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.StaffDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DtoCallback(entity = "staff")
public class StaffCallback implements Callback<StaffDTO> {

    private final Logger logger = LoggerFactory.getLogger(StaffCallback.class);

    @Override
    public void process(List<StaffDTO> data) {
        logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
    }
}
