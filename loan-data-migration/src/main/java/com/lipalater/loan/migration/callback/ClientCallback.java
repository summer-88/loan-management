package com.lipalater.loan.migration.callback;

import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.ClientDTO;
import com.lipalater.loan.migration.retrofit.RetrofitService;
import com.lipalater.loan.migration.util.FastjsonUtil;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@DtoCallback(entity = "client")
@RequiredArgsConstructor
@Slf4j
public class ClientCallback implements Callback<ClientDTO> {

  private final RetrofitService retrofitService;

  @Override
  public void process(List<ClientDTO> data) {
    log.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
    if (!data.isEmpty()) {
      for (ClientDTO datum : data) {
        String item = retrofitService.queryClientDetail(datum.getId());
        log.info("===> item:{} => {}", datum.getId(), item);

        String identifiers = retrofitService.queryClientIdentifiers(datum.getId());
        log.info("===> item:{} => {}", datum.getId(), identifiers);

        String accounts = retrofitService.queryClientAccounts(datum.getId());
        log.info("===> item:{} => {}", datum.getId(), accounts);

        String images = retrofitService.queryClientImages(datum.getId());
        log.info("===> item:{} => {}", datum.getId(), images);
      }
    }
  }
}
