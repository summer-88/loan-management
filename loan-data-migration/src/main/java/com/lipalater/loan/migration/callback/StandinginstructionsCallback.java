package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.StandinginstructionsDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@DtoCallback(entity = "standinginstructions")
@Slf4j
public class StandinginstructionsCallback implements Callback<StandinginstructionsDTO> {

  @Override
  public void process(List<StandinginstructionsDTO> data) {
    log.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
  }
}
