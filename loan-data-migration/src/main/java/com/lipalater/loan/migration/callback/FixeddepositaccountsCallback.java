package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.FixeddepositaccountsDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@DtoCallback(entity = "fixeddepositaccounts")
@Slf4j
public class FixeddepositaccountsCallback implements Callback<FixeddepositaccountsDTO> {

  @Override
  public void process(List<FixeddepositaccountsDTO> data) {
    log.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
  }
}
