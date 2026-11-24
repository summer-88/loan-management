package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.ShareProductDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@DtoCallback(entity = "share-product")
@Slf4j
public class ShareProductCallback implements Callback<ShareProductDTO> {

  @Override
  public void process(List<ShareProductDTO> data) {
    log.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
  }
}
