package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.ClientIdentifierTypeDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@DtoCallback(entity = "client-identifier-type")
@Slf4j
public class ClientIdentifierTypeCallback implements Callback<ClientIdentifierTypeDTO> {

  @Override
  public void process(List<ClientIdentifierTypeDTO> data) {
    log.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
  }
}
