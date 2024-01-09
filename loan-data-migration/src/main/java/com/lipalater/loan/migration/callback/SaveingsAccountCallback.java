package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.SaveingsAccountDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@DtoCallback(entity = "savingsaccounts")
public class SaveingsAccountCallback implements Callback<SaveingsAccountDTO> {

  private final Logger logger = LoggerFactory.getLogger(SaveingsAccountCallback.class);

  @Override
  public void process(List<SaveingsAccountDTO> data) {
    logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
  }
}
