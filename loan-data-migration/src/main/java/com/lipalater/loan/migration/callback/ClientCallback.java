package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.ClientDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@DtoCallback(entity = "client")
public class ClientCallback implements Callback<ClientDTO> {

  private final Logger logger = LoggerFactory.getLogger(ClientCallback.class);

  @Override
  public void process(List<ClientDTO> data) {
    logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
  }
}
