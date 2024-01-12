package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.ChargesDTO;
import com.lipalater.loan.migration.dto.OfficeDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DtoCallback(entity = "charges")
public class ChargesCallback implements Callback<ChargesDTO> {

  private final Logger logger = LoggerFactory.getLogger(ChargesCallback.class);

  @Override
  public void process(List<ChargesDTO> data) {
    logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
  }
}
