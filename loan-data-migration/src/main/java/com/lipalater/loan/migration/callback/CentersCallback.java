package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.CentersDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@DtoCallback(entity = "centers")
@Slf4j
public class CentersCallback implements Callback<CentersDTO> {

  @Override
  public void process(List<CentersDTO> data) {
    log.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
  }
}
