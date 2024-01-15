package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.FundsDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@DtoCallback(entity = "funds")
public class FundsCallback implements Callback<FundsDTO> {

  private final Logger logger = LoggerFactory.getLogger(FundsCallback.class);

  @Override
  public void process(List<FundsDTO> data) {
    logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
  }
}
